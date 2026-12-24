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
public final class i2a extends p1a implements j3c {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final kk7 F0;
    public final TL_iv.pageBlockTable c0;
    public final k3c d0;
    public final ArrayList e0;
    public final w6c[] f0;
    public final s2a g0;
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
    public s2a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public i2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(t2aVar, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new kk7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = cn.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        s2a s2aVar = null;
        k3c k3cVar = new k3c(a.b, this, null);
        this.d0 = k3cVar;
        k3cVar.setOrientation(0);
        k3cVar.setRowOrderPreserved(true);
        k3cVar.setDrawLines(pageblocktable.bordered);
        k3cVar.setStriped(pageblocktable.striped);
        k3cVar.setRtl(t2aVar.H());
        k3cVar.setFillWidth(false);
        k3cVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = cn.M(5.0f);
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            if (k3cVar.w != M || k3cVar.r != M2 || k3cVar.s != M3) {
                k3cVar.w = M;
                k3cVar.r = M2;
                k3cVar.s = M3;
                k3cVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        k3cVar.setMinimumCellHeight(cn.M(f));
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
                k3c k3cVar2 = this.d0;
                if (richText != null) {
                    k3cVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    k3cVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(t2a.w(richText2))) {
            s2a s2aVar2 = new s2a(t2aVar, t2aVar.l(pageblocktable.title, t2a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = s2aVar2;
            s2aVar2.r = true;
            this.h0 = cn.M(9.0f) + s2aVar2.b.getHeight();
            s2aVar = s2aVar2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (s2aVar != null) {
            i3 = s2aVar.r();
        } else {
            i3 = 0;
        }
        boolean C = t2aVar.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            d3c e = this.d0.e(i12);
            c3c c3cVar = e.b;
            if (c3cVar instanceof s2a) {
                this.e0.add((s2a) c3cVar);
                this.i0.add(new h2a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        s2a s2aVar3 = this.g0;
        if (s2aVar3 != null) {
            arrayList.add(s2aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (w6c[]) arrayList.toArray(new w6c[0]);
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
    public final w6c[] M() {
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
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s2a) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s2a) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            s2aVar.d(canvas, s2aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        t2a t2aVar = this.a;
        int i3 = t2aVar.S;
        b73 b73Var = t2aVar.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            k3cVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set(-t2aVar.S, 0.0f, cn.M(12.0f) + i, this.m0);
        b73Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
        b73Var.l(canvas, rectF, 2, 1.0f);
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
        d3c d3cVar = null;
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
            s2a s2aVar = this.g0;
            if (s2aVar != null && motionEvent.getY() < i5) {
                float l0 = l0();
                motionEvent.offsetLocation(-l0, 0.0f);
                boolean t = s2aVar.t(motionEvent);
                motionEvent.offsetLocation(l0, 0.0f);
                if (t) {
                    this.w0 = s2aVar;
                    this.x0 = l0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                k3c k3cVar = this.d0;
                int childCount = k3cVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    d3c e = k3cVar.e(i6);
                    if (e.b instanceof s2a) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                d3cVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (d3cVar != null) {
                    this.w0 = (s2a) d3cVar.b;
                    this.x0 = d3cVar.b() - this.o0;
                    this.y0 = d3cVar.c() + i5;
                    this.w0.V.set(d3cVar.p - d3cVar.b(), d3cVar.q - d3cVar.c(), (d3cVar.p + d3cVar.k) - d3cVar.b(), (d3cVar.q + d3cVar.l) - d3cVar.c());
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
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.c = (l0() + i) - s2aVar.n();
            s2aVar.d = i2;
            s2aVar.e = i3;
        }
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            d3c e = k3cVar.e(i4);
            c3c c3cVar = e.b;
            if (c3cVar instanceof s2a) {
                s2a s2aVar2 = (s2a) c3cVar;
                s2aVar2.c = ((e.b() + i) - this.o0) - s2aVar2.n();
                s2aVar2.d = e.c() + this.h0 + i2;
                s2aVar2.e = i3;
            }
        }
    }

    @Override
    public final c3c c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = t2a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        t2a t2aVar = this.a;
        SpannableStringBuilder l = t2aVar.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        s2a s2aVar = new s2a(t2aVar, l, i, alignment);
        s2aVar.r = true;
        return s2aVar;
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
        t2a t2aVar = this.a;
        if (t2aVar.D()) {
            i = l8c.dl;
        } else {
            i = l8c.cl;
        }
        int u0 = l8c.u0(i, t2aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (t2aVar.D()) {
            i2 = l8c.bl;
        } else {
            i2 = l8c.al;
        }
        paint3.setColor(l8c.u0(i2, t2aVar.D));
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
        p1a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                s2a s2aVar = (s2a) arrayList.get(i);
                if (s2aVar != null && (staticLayout = s2aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        s2a s2aVar = this.g0;
        if (s2aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = s2aVar.h;
        int i3 = s2aVar.f;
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
        d3c e;
        int i3;
        k3c k3cVar;
        int i4;
        int i5;
        b73 b73Var;
        s2a s2aVar;
        yn ynVar;
        yn ynVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        s2a s2aVar2 = this.g0;
        if (s2aVar2 != null && (ynVar2 = s2aVar2.I) != null && !ynVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            co.drawAnimatedEmojis(canvas, s2aVar2.b, s2aVar2.I, 0.0f, s2aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                yn ynVar3 = ((s2a) arrayList.get(i6)).I;
                if (ynVar3 != null && !ynVar3.a.isEmpty()) {
                    t2a t2aVar = this.a;
                    int i7 = t2aVar.S;
                    b73 b73Var2 = t2aVar.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    k3c k3cVar2 = this.d0;
                    int childCount = k3cVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        c3c c3cVar = k3cVar2.e(i8).b;
                        if ((c3cVar instanceof s2a) && (ynVar = (s2aVar = (s2a) c3cVar).I) != null && !ynVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            k3cVar = k3cVar2;
                            i4 = childCount;
                            i5 = i8;
                            b73Var = b73Var2;
                            i3 = saveLayerAlpha;
                            co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, s2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            k3cVar = k3cVar2;
                            i4 = childCount;
                            i5 = i8;
                            b73Var = b73Var2;
                        }
                        i8 = i5 + 1;
                        b73Var2 = b73Var;
                        k3cVar2 = k3cVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    b73 b73Var3 = b73Var2;
                    canvas.restore();
                    RectF rectF = cn.P;
                    rectF.set(-t2aVar.S, 0.0f, cn.M(12.0f) + i, this.m0);
                    b73Var3.l(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
                    b73Var3.l(canvas, rectF, 2, 1.0f);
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
        h2a h2aVar;
        float f;
        int i3;
        k3c k3cVar;
        int i4;
        int i5;
        int i6;
        float f2;
        pw7 pw7Var = this.O;
        if (pw7Var != null && pw7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && pw7Var.d((nw7) arrayList.get(0)) >= 0) {
                float c = pw7Var.c((nw7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                s2a s2aVar = this.g0;
                if (s2aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    s2aVar.d(canvas, s2aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                t2a t2aVar = this.a;
                int i7 = t2aVar.S;
                b73 b73Var = t2aVar.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                k3c k3cVar2 = this.d0;
                int childCount = k3cVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    d3c e = k3cVar2.e(i8);
                    if (i9 < arrayList.size() && ((h2a) arrayList.get(i9)).b == e) {
                        h2aVar = (h2a) arrayList.get(i9);
                        i9++;
                    } else {
                        h2aVar = null;
                    }
                    int i10 = i9;
                    if (h2aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!pw7Var.i(h2aVar)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (pw7Var.g(h2aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof s2a) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                s2a s2aVar2 = (s2a) e.b;
                                if (pw7Var.g(h2aVar)) {
                                    i6 = pw7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (pw7Var.g(h2aVar)) {
                                    f2 = pw7Var.f;
                                } else {
                                    f2 = f;
                                }
                                s2aVar2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = pw7Var.c(h2aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    k3cVar = k3cVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    k3cVar = k3cVar2;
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
                                k3cVar2 = k3cVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        k3cVar = k3cVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        k3cVar2 = k3cVar;
                    }
                    k3cVar = k3cVar2;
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
                    k3cVar2 = k3cVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-t2aVar.S, f6, cn.M(12.0f) + i, this.m0);
                b73Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
                b73Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        d3c e;
        s2a s2aVar;
        Rect rect = this.b;
        s2a s2aVar2 = this.g0;
        if (s2aVar2 != null && s2aVar2.o(characterStyle, h1aVar)) {
            h1aVar.e = (l0() + rect.left) - s2aVar2.n();
            h1aVar.f = i + rect.top;
            return true;
        }
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c3c c3cVar = k3cVar.e(i2).b;
            if (c3cVar instanceof s2a) {
                if (((s2a) c3cVar).o(characterStyle, h1aVar)) {
                    h1aVar.e = ((e.b() + rect.left) - this.o0) - s2aVar.n();
                    h1aVar.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(c3c c3cVar, int i) {
    }
}
