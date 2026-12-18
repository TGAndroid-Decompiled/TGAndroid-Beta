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
public final class r0a extends yz9 implements i1c {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final zi7 F0;
    public final TL_iv.pageBlockTable c0;
    public final j1c d0;
    public final ArrayList e0;
    public final u4c[] f0;
    public final c1a g0;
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
    public c1a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public r0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(d1aVar, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new zi7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = cm.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        c1a c1aVar = null;
        j1c j1cVar = new j1c(a.b, this, null);
        this.d0 = j1cVar;
        j1cVar.setOrientation(0);
        j1cVar.setRowOrderPreserved(true);
        j1cVar.setDrawLines(pageblocktable.bordered);
        j1cVar.setStriped(pageblocktable.striped);
        j1cVar.setRtl(d1aVar.H());
        j1cVar.setFillWidth(false);
        j1cVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = cm.M(5.0f);
            int M2 = cm.M(5.0f);
            int M3 = cm.M(5.0f);
            if (j1cVar.w != M || j1cVar.r != M2 || j1cVar.s != M3) {
                j1cVar.w = M;
                j1cVar.r = M2;
                j1cVar.s = M3;
                j1cVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        j1cVar.setMinimumCellHeight(cm.M(f));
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
                j1c j1cVar2 = this.d0;
                if (richText != null) {
                    j1cVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    j1cVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(d1a.w(richText2))) {
            c1a c1aVar2 = new c1a(d1aVar, d1aVar.l(pageblocktable.title, d1a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = c1aVar2;
            c1aVar2.r = true;
            this.h0 = cm.M(9.0f) + c1aVar2.b.getHeight();
            c1aVar = c1aVar2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (c1aVar != null) {
            i3 = c1aVar.r();
        } else {
            i3 = 0;
        }
        boolean C = d1aVar.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            c1c e = this.d0.e(i12);
            b1c b1cVar = e.b;
            if (b1cVar instanceof c1a) {
                this.e0.add((c1a) b1cVar);
                this.i0.add(new q0a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        c1a c1aVar3 = this.g0;
        if (c1aVar3 != null) {
            arrayList.add(c1aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (u4c[]) arrayList.toArray(new u4c[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return cm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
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
    public final u4c[] M() {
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
        c1a c1aVar = this.g0;
        if (c1aVar != null) {
            c1aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c1a) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        c1a c1aVar = this.g0;
        if (c1aVar != null) {
            c1aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c1a) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        c1a c1aVar = this.g0;
        if (c1aVar != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            c1aVar.d(canvas, c1aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        d1a d1aVar = this.a;
        int i3 = d1aVar.S;
        re3 re3Var = d1aVar.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        j1c j1cVar = this.d0;
        int childCount = j1cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            j1cVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = cm.P;
        rectF.set(-d1aVar.S, 0.0f, cm.M(12.0f) + i, this.m0);
        re3Var.n(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - cm.M(12.0f), 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0);
        re3Var.n(canvas, rectF, 2, 1.0f);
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
        c1c c1cVar = null;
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
            c1a c1aVar = this.g0;
            if (c1aVar != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = c1aVar.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.w0 = c1aVar;
                    this.x0 = k0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                j1c j1cVar = this.d0;
                int childCount = j1cVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    c1c e = j1cVar.e(i6);
                    if (e.b instanceof c1a) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                c1cVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (c1cVar != null) {
                    this.w0 = (c1a) c1cVar.b;
                    this.x0 = c1cVar.b() - this.o0;
                    this.y0 = c1cVar.c() + i5;
                    this.w0.V.set(c1cVar.p - c1cVar.b(), c1cVar.q - c1cVar.c(), (c1cVar.p + c1cVar.k) - c1cVar.b(), (c1cVar.q + c1cVar.l) - c1cVar.c());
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
                    View view2 = this.b0;
                    if (view2 != null) {
                        view2.invalidate();
                        return true;
                    }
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
        c1a c1aVar = this.g0;
        if (c1aVar != null) {
            c1aVar.c = (k0() + i) - c1aVar.n();
            c1aVar.d = i2;
            c1aVar.e = i3;
        }
        j1c j1cVar = this.d0;
        int childCount = j1cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            c1c e = j1cVar.e(i4);
            b1c b1cVar = e.b;
            if (b1cVar instanceof c1a) {
                c1a c1aVar2 = (c1a) b1cVar;
                c1aVar2.c = ((e.b() + i) - this.o0) - c1aVar2.n();
                c1aVar2.d = e.c() + this.h0 + i2;
                c1aVar2.e = i3;
            }
        }
    }

    @Override
    public final b1c c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = d1a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        d1a d1aVar = this.a;
        SpannableStringBuilder l = d1aVar.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        c1a c1aVar = new c1a(d1aVar, l, i, alignment);
        c1aVar.r = true;
        return c1aVar;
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
            this.p0.setStrokeWidth(cm.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(cm.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        d1a d1aVar = this.a;
        if (d1aVar.D()) {
            i = j6c.dl;
        } else {
            i = j6c.cl;
        }
        int u0 = j6c.u0(i, d1aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (d1aVar.D()) {
            i2 = j6c.bl;
        } else {
            i2 = j6c.al;
        }
        paint3.setColor(j6c.u0(i2, d1aVar.D));
        this.s0.setColor(167772160);
    }

    public final int k0() {
        c1a c1aVar = this.g0;
        if (c1aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = c1aVar.h;
        int i3 = c1aVar.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        yz9.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                c1a c1aVar = (c1a) arrayList.get(i);
                if (c1aVar != null && (staticLayout = c1aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        c1c e;
        int i3;
        j1c j1cVar;
        int i4;
        int i5;
        re3 re3Var;
        c1a c1aVar;
        ym ymVar;
        ym ymVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        c1a c1aVar2 = this.g0;
        if (c1aVar2 != null && (ymVar2 = c1aVar2.I) != null && !ymVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            cn.drawAnimatedEmojis(canvas, c1aVar2.b, c1aVar2.I, 0.0f, c1aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                ym ymVar3 = ((c1a) arrayList.get(i6)).I;
                if (ymVar3 != null && !ymVar3.a.isEmpty()) {
                    d1a d1aVar = this.a;
                    int i7 = d1aVar.S;
                    re3 re3Var2 = d1aVar.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    j1c j1cVar2 = this.d0;
                    int childCount = j1cVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        b1c b1cVar = j1cVar2.e(i8).b;
                        if ((b1cVar instanceof c1a) && (ymVar = (c1aVar = (c1a) b1cVar).I) != null && !ymVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            j1cVar = j1cVar2;
                            i4 = childCount;
                            i5 = i8;
                            re3Var = re3Var2;
                            i3 = saveLayerAlpha;
                            cn.drawAnimatedEmojis(canvas, c1aVar.b, c1aVar.I, 0.0f, c1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            j1cVar = j1cVar2;
                            i4 = childCount;
                            i5 = i8;
                            re3Var = re3Var2;
                        }
                        i8 = i5 + 1;
                        re3Var2 = re3Var;
                        j1cVar2 = j1cVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    re3 re3Var3 = re3Var2;
                    canvas.restore();
                    RectF rectF = cm.P;
                    rectF.set(-d1aVar.S, 0.0f, cm.M(12.0f) + i, this.m0);
                    re3Var3.n(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - cm.M(12.0f), 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0);
                    re3Var3.n(canvas, rectF, 2, 1.0f);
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
        q0a q0aVar;
        float f;
        int i3;
        j1c j1cVar;
        int i4;
        int i5;
        int i6;
        float f2;
        ev7 ev7Var = this.O;
        if (ev7Var != null && ev7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && ev7Var.d((cv7) arrayList.get(0)) >= 0) {
                float c = ev7Var.c((cv7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                c1a c1aVar = this.g0;
                if (c1aVar != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    c1aVar.d(canvas, c1aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                d1a d1aVar = this.a;
                int i7 = d1aVar.S;
                re3 re3Var = d1aVar.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                j1c j1cVar2 = this.d0;
                int childCount = j1cVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    c1c e = j1cVar2.e(i8);
                    if (i9 < arrayList.size() && ((q0a) arrayList.get(i9)).b == e) {
                        q0aVar = (q0a) arrayList.get(i9);
                        i9++;
                    } else {
                        q0aVar = null;
                    }
                    int i10 = i9;
                    if (q0aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!ev7Var.i(q0aVar)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (ev7Var.g(q0aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof c1a) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                c1a c1aVar2 = (c1a) e.b;
                                if (ev7Var.g(q0aVar)) {
                                    i6 = ev7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (ev7Var.g(q0aVar)) {
                                    f2 = ev7Var.f;
                                } else {
                                    f2 = f;
                                }
                                c1aVar2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = ev7Var.c(q0aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    j1cVar = j1cVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    j1cVar = j1cVar2;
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
                                j1cVar2 = j1cVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        j1cVar = j1cVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        j1cVar2 = j1cVar;
                    }
                    j1cVar = j1cVar2;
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
                    j1cVar2 = j1cVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = cm.P;
                rectF.set(-d1aVar.S, f6, cm.M(12.0f) + i, this.m0);
                re3Var.n(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - cm.M(12.0f), 0.0f, ((d1aVar.C + d1aVar.T) - rect.left) - rect.right, this.m0);
                re3Var.n(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        c1c e;
        c1a c1aVar;
        Rect rect = this.b;
        c1a c1aVar2 = this.g0;
        if (c1aVar2 != null && c1aVar2.o(characterStyle, qz9Var)) {
            qz9Var.e = (k0() + rect.left) - c1aVar2.n();
            qz9Var.f = i + rect.top;
            return true;
        }
        j1c j1cVar = this.d0;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b1c b1cVar = j1cVar.e(i2).b;
            if (b1cVar instanceof c1a) {
                if (((c1a) b1cVar).o(characterStyle, qz9Var)) {
                    qz9Var.e = ((e.b() + rect.left) - this.o0) - c1aVar.n();
                    qz9Var.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void k(b1c b1cVar, int i) {
    }
}
