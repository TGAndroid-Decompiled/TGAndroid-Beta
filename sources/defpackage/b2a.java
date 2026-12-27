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
public final class b2a extends i1a implements omd {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final ak7 F0;
    public final TL_iv.pageBlockTable c0;
    public final pmd d0;
    public final ArrayList e0;
    public final aqd[] f0;
    public final l2a g0;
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
    public l2a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public b2a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(m2aVar, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new ak7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = an.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        l2a l2aVar = null;
        pmd pmdVar = new pmd(a.b, this, null);
        this.d0 = pmdVar;
        pmdVar.setOrientation(0);
        pmdVar.setRowOrderPreserved(true);
        pmdVar.setDrawLines(pageblocktable.bordered);
        pmdVar.setStriped(pageblocktable.striped);
        pmdVar.setRtl(m2aVar.H());
        pmdVar.setFillWidth(false);
        pmdVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = an.M(5.0f);
            int M2 = an.M(5.0f);
            int M3 = an.M(5.0f);
            if (pmdVar.w != M || pmdVar.r != M2 || pmdVar.s != M3) {
                pmdVar.w = M;
                pmdVar.r = M2;
                pmdVar.s = M3;
                pmdVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        pmdVar.setMinimumCellHeight(an.M(f));
        if (!pageblocktable.rows.isEmpty()) {
            l6c l6cVar = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i4 = 0; i4 < l6cVar.cells.size(); i4++) {
                int i5 = l6cVar.cells.get(i4).colspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                i2 += i5;
            }
        } else {
            i2 = 0;
        }
        for (int i6 = 0; i6 < pageblocktable.rows.size(); i6++) {
            l6c l6cVar2 = pageblocktable.rows.get(i6);
            int i7 = 0;
            for (int i8 = 0; i8 < l6cVar2.cells.size(); i8++) {
                TL_iv.pageTableCell pagetablecell = l6cVar2.cells.get(i8);
                int i9 = pagetablecell.colspan;
                i9 = i9 == 0 ? 1 : i9;
                int i10 = pagetablecell.rowspan;
                i10 = i10 == 0 ? 1 : i10;
                TL_iv.RichText richText = pagetablecell.text;
                pmd pmdVar2 = this.d0;
                if (richText != null) {
                    pmdVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    pmdVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(m2a.w(richText2))) {
            l2a l2aVar2 = new l2a(m2aVar, m2aVar.l(pageblocktable.title, m2a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = l2aVar2;
            l2aVar2.r = true;
            this.h0 = an.M(9.0f) + l2aVar2.b.getHeight();
            l2aVar = l2aVar2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (l2aVar != null) {
            i3 = l2aVar.r();
        } else {
            i3 = 0;
        }
        boolean C = m2aVar.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            imd e = this.d0.e(i12);
            hmd hmdVar = e.b;
            if (hmdVar instanceof l2a) {
                this.e0.add((l2a) hmdVar);
                this.i0.add(new a2a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        l2a l2aVar3 = this.g0;
        if (l2aVar3 != null) {
            arrayList.add(l2aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (aqd[]) arrayList.toArray(new aqd[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return an.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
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
    public final aqd[] M() {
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
        l2a l2aVar = this.g0;
        if (l2aVar != null) {
            l2aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l2a) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        l2a l2aVar = this.g0;
        if (l2aVar != null) {
            l2aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l2a) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        l2a l2aVar = this.g0;
        if (l2aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            l2aVar.d(canvas, l2aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        m2a m2aVar = this.a;
        int i3 = m2aVar.S;
        t63 t63Var = m2aVar.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        pmd pmdVar = this.d0;
        int childCount = pmdVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            pmdVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = an.P;
        rectF.set(-m2aVar.S, 0.0f, an.M(12.0f) + i, this.m0);
        t63Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - an.M(12.0f), 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0);
        t63Var.l(canvas, rectF, 2, 1.0f);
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
        imd imdVar = null;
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
            l2a l2aVar = this.g0;
            if (l2aVar != null && motionEvent.getY() < i5) {
                float l0 = l0();
                motionEvent.offsetLocation(-l0, 0.0f);
                boolean t = l2aVar.t(motionEvent);
                motionEvent.offsetLocation(l0, 0.0f);
                if (t) {
                    this.w0 = l2aVar;
                    this.x0 = l0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                pmd pmdVar = this.d0;
                int childCount = pmdVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    imd e = pmdVar.e(i6);
                    if (e.b instanceof l2a) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                imdVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (imdVar != null) {
                    this.w0 = (l2a) imdVar.b;
                    this.x0 = imdVar.b() - this.o0;
                    this.y0 = imdVar.c() + i5;
                    this.w0.V.set(imdVar.p - imdVar.b(), imdVar.q - imdVar.c(), (imdVar.p + imdVar.k) - imdVar.b(), (imdVar.q + imdVar.l) - imdVar.c());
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
        l2a l2aVar = this.g0;
        if (l2aVar != null) {
            l2aVar.c = (l0() + i) - l2aVar.n();
            l2aVar.d = i2;
            l2aVar.e = i3;
        }
        pmd pmdVar = this.d0;
        int childCount = pmdVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            imd e = pmdVar.e(i4);
            hmd hmdVar = e.b;
            if (hmdVar instanceof l2a) {
                l2a l2aVar2 = (l2a) hmdVar;
                l2aVar2.c = ((e.b() + i) - this.o0) - l2aVar2.n();
                l2aVar2.d = e.c() + this.h0 + i2;
                l2aVar2.e = i3;
            }
        }
    }

    @Override
    public final hmd c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = m2a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        m2a m2aVar = this.a;
        SpannableStringBuilder l = m2aVar.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        l2a l2aVar = new l2a(m2aVar, l, i, alignment);
        l2aVar.r = true;
        return l2aVar;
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
            this.p0.setStrokeWidth(an.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(an.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        m2a m2aVar = this.a;
        if (m2aVar.D()) {
            i = ord.dl;
        } else {
            i = ord.cl;
        }
        int u0 = ord.u0(i, m2aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (m2aVar.D()) {
            i2 = ord.bl;
        } else {
            i2 = ord.al;
        }
        paint3.setColor(ord.u0(i2, m2aVar.D));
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
        i1a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                l2a l2aVar = (l2a) arrayList.get(i);
                if (l2aVar != null && (staticLayout = l2aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        l2a l2aVar = this.g0;
        if (l2aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = l2aVar.h;
        int i3 = l2aVar.f;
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
        imd e;
        int i3;
        pmd pmdVar;
        int i4;
        int i5;
        t63 t63Var;
        l2a l2aVar;
        wn wnVar;
        wn wnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        l2a l2aVar2 = this.g0;
        if (l2aVar2 != null && (wnVar2 = l2aVar2.I) != null && !wnVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            ao.drawAnimatedEmojis(canvas, l2aVar2.b, l2aVar2.I, 0.0f, l2aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                wn wnVar3 = ((l2a) arrayList.get(i6)).I;
                if (wnVar3 != null && !wnVar3.a.isEmpty()) {
                    m2a m2aVar = this.a;
                    int i7 = m2aVar.S;
                    t63 t63Var2 = m2aVar.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    pmd pmdVar2 = this.d0;
                    int childCount = pmdVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        hmd hmdVar = pmdVar2.e(i8).b;
                        if ((hmdVar instanceof l2a) && (wnVar = (l2aVar = (l2a) hmdVar).I) != null && !wnVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            pmdVar = pmdVar2;
                            i4 = childCount;
                            i5 = i8;
                            t63Var = t63Var2;
                            i3 = saveLayerAlpha;
                            ao.drawAnimatedEmojis(canvas, l2aVar.b, l2aVar.I, 0.0f, l2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            pmdVar = pmdVar2;
                            i4 = childCount;
                            i5 = i8;
                            t63Var = t63Var2;
                        }
                        i8 = i5 + 1;
                        t63Var2 = t63Var;
                        pmdVar2 = pmdVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    t63 t63Var3 = t63Var2;
                    canvas.restore();
                    RectF rectF = an.P;
                    rectF.set(-m2aVar.S, 0.0f, an.M(12.0f) + i, this.m0);
                    t63Var3.l(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - an.M(12.0f), 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0);
                    t63Var3.l(canvas, rectF, 2, 1.0f);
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
        a2a a2aVar;
        float f;
        int i3;
        pmd pmdVar;
        int i4;
        int i5;
        int i6;
        float f2;
        lw7 lw7Var = this.O;
        if (lw7Var != null && lw7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && lw7Var.d((jw7) arrayList.get(0)) >= 0) {
                float c = lw7Var.c((jw7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                l2a l2aVar = this.g0;
                if (l2aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    l2aVar.d(canvas, l2aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                m2a m2aVar = this.a;
                int i7 = m2aVar.S;
                t63 t63Var = m2aVar.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                pmd pmdVar2 = this.d0;
                int childCount = pmdVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    imd e = pmdVar2.e(i8);
                    if (i9 < arrayList.size() && ((a2a) arrayList.get(i9)).b == e) {
                        a2aVar = (a2a) arrayList.get(i9);
                        i9++;
                    } else {
                        a2aVar = null;
                    }
                    int i10 = i9;
                    if (a2aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!lw7Var.i(a2aVar)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (lw7Var.g(a2aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof l2a) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                l2a l2aVar2 = (l2a) e.b;
                                if (lw7Var.g(a2aVar)) {
                                    i6 = lw7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (lw7Var.g(a2aVar)) {
                                    f2 = lw7Var.f;
                                } else {
                                    f2 = f;
                                }
                                l2aVar2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = lw7Var.c(a2aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    pmdVar = pmdVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    pmdVar = pmdVar2;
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
                                pmdVar2 = pmdVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        pmdVar = pmdVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        pmdVar2 = pmdVar;
                    }
                    pmdVar = pmdVar2;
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
                    pmdVar2 = pmdVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = an.P;
                rectF.set(-m2aVar.S, f6, an.M(12.0f) + i, this.m0);
                t63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - an.M(12.0f), 0.0f, ((m2aVar.C + m2aVar.T) - rect.left) - rect.right, this.m0);
                t63Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        imd e;
        l2a l2aVar;
        Rect rect = this.b;
        l2a l2aVar2 = this.g0;
        if (l2aVar2 != null && l2aVar2.o(characterStyle, a1aVar)) {
            a1aVar.e = (l0() + rect.left) - l2aVar2.n();
            a1aVar.f = i + rect.top;
            return true;
        }
        pmd pmdVar = this.d0;
        int childCount = pmdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hmd hmdVar = pmdVar.e(i2).b;
            if (hmdVar instanceof l2a) {
                if (((l2a) hmdVar).o(characterStyle, a1aVar)) {
                    a1aVar.e = ((e.b() + rect.left) - this.o0) - l2aVar.n();
                    a1aVar.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(hmd hmdVar, int i) {
    }
}
