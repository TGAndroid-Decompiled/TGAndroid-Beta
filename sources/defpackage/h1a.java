package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
public final class h1a extends o0a implements d2c {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final vj7 F0;
    public final TL_iv.pageBlockTable c0;
    public final e2c d0;
    public final ArrayList e0;
    public final p5c[] f0;
    public final r1a g0;
    public final int h0;
    public final ArrayList i0;
    public final int j0;
    public final int k0;
    public int l0;
    public int m0;
    public final int n0;
    public int o0;
    public Paint p0;
    public Paint q0;
    public Paint r0;
    public Paint s0;
    public float t0;
    public int u0;
    public boolean v0;
    public r1a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public h1a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(s1aVar, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new vj7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = cn.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        r1a r1aVar = null;
        e2c e2cVar = new e2c(a.b, this, null);
        this.d0 = e2cVar;
        e2cVar.setOrientation(0);
        e2cVar.setRowOrderPreserved(true);
        e2cVar.setDrawLines(pageblocktable.bordered);
        e2cVar.setStriped(pageblocktable.striped);
        e2cVar.setRtl(s1aVar.H());
        e2cVar.setFillWidth(false);
        e2cVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = cn.M(5.0f);
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            if (e2cVar.w != M || e2cVar.r != M2 || e2cVar.s != M3) {
                e2cVar.w = M;
                e2cVar.r = M2;
                e2cVar.s = M3;
                e2cVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        e2cVar.setMinimumCellHeight(cn.M(f));
        if (!pageblocktable.rows.isEmpty()) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i4 = 0; i4 < pagetablerow.cells.size(); i4++) {
                int i5 = pagetablerow.cells.get(i4).colspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                i2 += i5;
            }
        } else {
            i2 = 0;
        }
        for (int i6 = 0; i6 < pageblocktable.rows.size(); i6++) {
            TL_iv.pageTableRow pagetablerow2 = pageblocktable.rows.get(i6);
            int i7 = 0;
            for (int i8 = 0; i8 < pagetablerow2.cells.size(); i8++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i8);
                int i9 = pagetablecell.colspan;
                i9 = i9 == 0 ? 1 : i9;
                int i10 = pagetablecell.rowspan;
                i10 = i10 == 0 ? 1 : i10;
                TL_iv.RichText richText = pagetablecell.text;
                e2c e2cVar2 = this.d0;
                if (richText != null) {
                    e2cVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    e2cVar2.b(i7, i6, i9, i10);
                }
                i7 += i9;
            }
        }
        this.d0.setColumnCount(i2);
        this.d0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.d0.getMeasuredWidth();
        this.m0 = this.d0.getMeasuredHeight();
        this.n0 = Math.max(0, measuredWidth - this.j0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(s1a.w(richText2))) {
            r1a r1aVar2 = new r1a(s1aVar, s1aVar.l(pageblocktable.title, s1a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = r1aVar2;
            r1aVar2.r = true;
            this.h0 = cn.M(9.0f) + r1aVar2.b.getHeight();
            r1aVar = r1aVar2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (r1aVar != null) {
            i3 = r1aVar.r();
        } else {
            i3 = 0;
        }
        boolean C = s1aVar.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            x1c e = this.d0.e(i12);
            w1c w1cVar = e.b;
            if (w1cVar instanceof r1a) {
                this.e0.add((r1a) w1cVar);
                this.i0.add(new g1a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        r1a r1aVar3 = this.g0;
        if (r1aVar3 != null) {
            arrayList.add(r1aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (p5c[]) arrayList.toArray(new p5c[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return cn.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override
    public final p5c[] M() {
        return this.f0;
    }

    @Override
    public final boolean Q() {
        if (!this.v0) {
            OverScroller overScroller = this.E0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void U() {
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r1a) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r1a) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            r1aVar.d(canvas, r1aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        s1a s1aVar = this.a;
        int i3 = s1aVar.S;
        z63 z63Var = s1aVar.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            e2cVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set(-s1aVar.S, 0.0f, cn.M(12.0f) + i, this.m0);
        z63Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
        z63Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int i;
        int i2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.n0;
        x1c x1cVar = null;
        int i4 = 0;
        if (actionMasked == 0) {
            if (this.A0 == 0 && (view = this.b0) != null) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                this.A0 = viewConfiguration.getScaledTouchSlop();
                this.B0 = viewConfiguration.getScaledMinimumFlingVelocity();
                this.C0 = viewConfiguration.getScaledMaximumFlingVelocity();
            }
            OverScroller overScroller = this.E0;
            if (overScroller == null && this.b0 != null) {
                overScroller = new OverScroller(this.b0.getContext());
                this.E0 = overScroller;
            }
            if (overScroller != null && !overScroller.isFinished()) {
                this.E0.forceFinished(true);
            }
            this.t0 = motionEvent.getX();
            motionEvent.getY();
            this.u0 = this.o0;
            this.v0 = false;
            VelocityTracker velocityTracker2 = this.D0;
            if (velocityTracker2 == null) {
                this.D0 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.D0.addMovement(motionEvent);
            this.w0 = null;
            this.z0 = false;
            int i5 = this.h0;
            r1a r1aVar = this.g0;
            if (r1aVar != null && motionEvent.getY() < i5) {
                float l0 = l0();
                motionEvent.offsetLocation(-l0, 0.0f);
                boolean t = r1aVar.t(motionEvent);
                motionEvent.offsetLocation(l0, 0.0f);
                if (t) {
                    this.w0 = r1aVar;
                    this.x0 = l0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                e2c e2cVar = this.d0;
                int childCount = e2cVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    x1c e = e2cVar.e(i6);
                    if (e.b instanceof r1a) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                x1cVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (x1cVar != null) {
                    this.w0 = (r1a) x1cVar.b;
                    this.x0 = x1cVar.b() - this.o0;
                    this.y0 = x1cVar.c() + i5;
                    this.w0.V.set(x1cVar.p - x1cVar.b(), x1cVar.q - x1cVar.c(), (x1cVar.p + x1cVar.k) - x1cVar.b(), (x1cVar.q + x1cVar.l) - x1cVar.c());
                    motionEvent.offsetLocation(-this.x0, -this.y0);
                    this.z0 = this.w0.t(motionEvent);
                    motionEvent.offsetLocation(this.x0, this.y0);
                }
            }
            if (this.z0 || i3 > 0) {
                return true;
            }
            return false;
        }
        if (actionMasked == 2) {
            VelocityTracker velocityTracker3 = this.D0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x2 = motionEvent.getX() - this.t0;
            if (!this.v0 && i3 > 0 && Math.abs(x2) > this.A0) {
                this.v0 = true;
                b0(true);
                if (this.z0 && this.w0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.x0, -this.y0);
                    this.w0.t(obtain);
                    obtain.recycle();
                    this.z0 = false;
                }
            }
            if (this.v0) {
                int i7 = (int) (this.u0 - x2);
                if (i7 >= 0) {
                    i4 = i7;
                }
                if (i4 <= i3) {
                    i3 = i4;
                }
                if (i3 != this.o0) {
                    this.o0 = i3;
                    a0(this.Y, this.Z, this.a0);
                    k0();
                    return true;
                }
            } else {
                return this.z0;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.v0;
                this.v0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.D0) != null && this.E0 != null && this.b0 != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.D0.computeCurrentVelocity(1000, this.C0);
                        float f2 = -this.D0.getXVelocity();
                        if (Math.abs(f2) > this.B0) {
                            this.E0.fling(this.o0, 0, (int) f2, 0, 0, this.n0, 0, 0);
                            this.b0.postOnAnimation(this.F0);
                        }
                    }
                }
                if (!z && this.z0 && this.w0 != null) {
                    motionEvent.offsetLocation(-this.x0, -this.y0);
                    this.w0.t(motionEvent);
                    motionEvent.offsetLocation(this.x0, this.y0);
                }
                boolean z2 = this.z0;
                this.z0 = false;
                this.w0 = null;
                VelocityTracker velocityTracker4 = this.D0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.D0 = null;
                }
                if (z || z2) {
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.c = (l0() + i) - r1aVar.n();
            r1aVar.d = i2;
            r1aVar.e = i3;
        }
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            x1c e = e2cVar.e(i4);
            w1c w1cVar = e.b;
            if (w1cVar instanceof r1a) {
                r1a r1aVar2 = (r1a) w1cVar;
                r1aVar2.c = ((e.b() + i) - this.o0) - r1aVar2.n();
                r1aVar2.d = e.c() + this.h0 + i2;
                r1aVar2.e = i3;
            }
        }
    }

    @Override
    public final w1c c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = s1a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        s1a s1aVar = this.a;
        SpannableStringBuilder l = s1aVar.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        r1a r1aVar = new r1a(s1aVar, l, i, alignment);
        r1aVar.r = true;
        return r1aVar;
    }

    @Override
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override
    public final Paint getStripPaint() {
        j0();
        return this.s0;
    }

    public final void j0() {
        int i;
        int i2;
        if (this.p0 == null) {
            Paint paint = new Paint(1);
            this.p0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.p0.setStrokeWidth(cn.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(cn.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        s1a s1aVar = this.a;
        if (s1aVar.D()) {
            i = d7c.dl;
        } else {
            i = d7c.cl;
        }
        int u0 = d7c.u0(i, s1aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (s1aVar.D()) {
            i2 = d7c.bl;
        } else {
            i2 = d7c.al;
        }
        paint3.setColor(d7c.u0(i2, s1aVar.D));
        this.s0.setColor(167772160);
    }

    public final void k0() {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
            if (this.a.v && (this.b0.getParent() instanceof View)) {
                ((View) this.b0.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        o0a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                r1a r1aVar = (r1a) arrayList.get(i);
                if (r1aVar != null && (staticLayout = r1aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append(", ");
                    }
                    spannableStringBuilder.append(staticLayout.getText());
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final int l0() {
        r1a r1aVar = this.g0;
        if (r1aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = r1aVar.h;
        int i3 = r1aVar.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        x1c e;
        int i3;
        e2c e2cVar;
        int i4;
        int i5;
        z63 z63Var;
        r1a r1aVar;
        yn ynVar;
        yn ynVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        r1a r1aVar2 = this.g0;
        if (r1aVar2 != null && (ynVar2 = r1aVar2.I) != null && !ynVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            co.drawAnimatedEmojis(canvas, r1aVar2.b, r1aVar2.I, 0.0f, r1aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        } else {
            z = false;
        }
        canvas.translate(0.0f, this.h0);
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                yn ynVar3 = ((r1a) arrayList.get(i6)).I;
                if (ynVar3 != null && !ynVar3.a.isEmpty()) {
                    s1a s1aVar = this.a;
                    int i7 = s1aVar.S;
                    z63 z63Var2 = s1aVar.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    e2c e2cVar2 = this.d0;
                    int childCount = e2cVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        w1c w1cVar = e2cVar2.e(i8).b;
                        if ((w1cVar instanceof r1a) && (ynVar = (r1aVar = (r1a) w1cVar).I) != null && !ynVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            e2cVar = e2cVar2;
                            i4 = childCount;
                            i5 = i8;
                            z63Var = z63Var2;
                            i3 = saveLayerAlpha;
                            co.drawAnimatedEmojis(canvas, r1aVar.b, r1aVar.I, 0.0f, r1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            e2cVar = e2cVar2;
                            i4 = childCount;
                            i5 = i8;
                            z63Var = z63Var2;
                        }
                        i8 = i5 + 1;
                        z63Var2 = z63Var;
                        e2cVar2 = e2cVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    z63 z63Var3 = z63Var2;
                    canvas.restore();
                    RectF rectF = cn.P;
                    rectF.set(-s1aVar.S, 0.0f, cn.M(12.0f) + i, this.m0);
                    z63Var3.l(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
                    z63Var3.l(canvas, rectF, 2, 1.0f);
                    canvas.restoreToCount(i9);
                    z2 = true;
                } else {
                    i6++;
                }
            } else {
                z2 = z;
                break;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override
    public final void u(Canvas canvas) {
        int i;
        int i2;
        g1a g1aVar;
        float f;
        int i3;
        e2c e2cVar;
        int i4;
        int i5;
        int i6;
        float f2;
        bw7 bw7Var = this.O;
        if (bw7Var != null && bw7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && bw7Var.d((zv7) arrayList.get(0)) >= 0) {
                float c = bw7Var.c((zv7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                r1a r1aVar = this.g0;
                if (r1aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    r1aVar.d(canvas, r1aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                s1a s1aVar = this.a;
                int i7 = s1aVar.S;
                z63 z63Var = s1aVar.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                e2c e2cVar2 = this.d0;
                int childCount = e2cVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    x1c e = e2cVar2.e(i8);
                    if (i9 < arrayList.size() && ((g1a) arrayList.get(i9)).b == e) {
                        g1aVar = (g1a) arrayList.get(i9);
                        i9++;
                    } else {
                        g1aVar = null;
                    }
                    int i10 = i9;
                    if (g1aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!bw7Var.i(g1aVar)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (bw7Var.g(g1aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof r1a) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                r1a r1aVar2 = (r1a) e.b;
                                if (bw7Var.g(g1aVar)) {
                                    i6 = bw7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (bw7Var.g(g1aVar)) {
                                    f2 = bw7Var.f;
                                } else {
                                    f2 = f;
                                }
                                r1aVar2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = bw7Var.c(g1aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    e2cVar = e2cVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    e2cVar = e2cVar2;
                                    i4 = childCount;
                                    i5 = i8;
                                    e.a(canvas, this.b0, false);
                                }
                                i8 = i5 + 1;
                                saveLayerAlpha = i3;
                                f4 = f5;
                                i9 = i10;
                                f3 = f;
                                childCount = i4;
                                e2cVar2 = e2cVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        e2cVar = e2cVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        e2cVar2 = e2cVar;
                    }
                    e2cVar = e2cVar2;
                    i4 = childCount;
                    i5 = i8;
                    f = f3;
                    i3 = saveLayerAlpha;
                    i8 = i5 + 1;
                    saveLayerAlpha = i3;
                    f4 = f5;
                    i9 = i10;
                    f3 = f;
                    childCount = i4;
                    e2cVar2 = e2cVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-s1aVar.S, f6, cn.M(12.0f) + i, this.m0);
                z63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
                z63Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        x1c e;
        r1a r1aVar;
        Rect rect = this.b;
        r1a r1aVar2 = this.g0;
        if (r1aVar2 != null && r1aVar2.o(characterStyle, g0aVar)) {
            g0aVar.e = (l0() + rect.left) - r1aVar2.n();
            g0aVar.f = i + rect.top;
            return true;
        }
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            w1c w1cVar = e2cVar.e(i2).b;
            if (w1cVar instanceof r1a) {
                if (((r1a) w1cVar).o(characterStyle, g0aVar)) {
                    g0aVar.e = ((e.b() + rect.left) - this.o0) - r1aVar.n();
                    g0aVar.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(w1c w1cVar, int i) {
    }
}
