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
public final class mu9 extends tt9 implements bhe {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final hw6 F0;
    public final TL_iv.pageBlockTable c0;
    public final che d0;
    public final ArrayList e0;
    public final ike[] f0;
    public final wu9 g0;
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
    public wu9 w0;
    public float x0;
    public float y0;
    public boolean z0;

    public mu9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(xu9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new hw6(this, (byte) 25);
        Rect rect2 = this.b;
        rect2.top = nm.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        wu9 wu9Var = null;
        che cheVar = new che(a.b, this, null);
        this.d0 = cheVar;
        cheVar.setOrientation(0);
        cheVar.setRowOrderPreserved(true);
        cheVar.setDrawLines(pageblocktable.bordered);
        cheVar.setStriped(pageblocktable.striped);
        cheVar.setRtl(xu9Var.H());
        cheVar.setFillWidth(false);
        cheVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = nm.M(5.0f);
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            if (cheVar.w != M || cheVar.r != M2 || cheVar.s != M3) {
                cheVar.w = M;
                cheVar.r = M2;
                cheVar.s = M3;
                cheVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        cheVar.setMinimumCellHeight(nm.M(f));
        if (!pageblocktable.rows.isEmpty()) {
            jkc jkcVar = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i4 = 0; i4 < jkcVar.cells.size(); i4++) {
                int i5 = jkcVar.cells.get(i4).colspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                i2 += i5;
            }
        } else {
            i2 = 0;
        }
        for (int i6 = 0; i6 < pageblocktable.rows.size(); i6++) {
            jkc jkcVar2 = pageblocktable.rows.get(i6);
            int i7 = 0;
            for (int i8 = 0; i8 < jkcVar2.cells.size(); i8++) {
                ikc ikcVar = jkcVar2.cells.get(i8);
                int i9 = ikcVar.colspan;
                i9 = i9 == 0 ? 1 : i9;
                int i10 = ikcVar.rowspan;
                i10 = i10 == 0 ? 1 : i10;
                TL_iv.RichText richText = ikcVar.text;
                che cheVar2 = this.d0;
                if (richText != null) {
                    cheVar2.c(ikcVar, i7, i6, i9);
                } else {
                    cheVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(xu9.w(richText2))) {
            wu9 wu9Var2 = new wu9(xu9Var, xu9Var.l(pageblocktable.title, xu9.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = wu9Var2;
            wu9Var2.r = true;
            this.h0 = nm.M(9.0f) + wu9Var2.b.getHeight();
            wu9Var = wu9Var2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (wu9Var != null) {
            i3 = wu9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = xu9Var.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            wge e = this.d0.e(i12);
            vge vgeVar = e.b;
            if (vgeVar instanceof wu9) {
                this.e0.add((wu9) vgeVar);
                this.i0.add(new lu9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        wu9 wu9Var3 = this.g0;
        if (wu9Var3 != null) {
            arrayList.add(wu9Var3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (ike[]) arrayList.toArray(new ike[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return nm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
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
    public final ike[] M() {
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
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wu9) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wu9) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            wu9Var.d(canvas, wu9Var.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        xu9 xu9Var = this.a;
        int i3 = xu9Var.S;
        cl2 cl2Var = xu9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            cheVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set(-xu9Var.S, 0.0f, nm.M(12.0f) + i, this.m0);
        cl2Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
        cl2Var.l(canvas, rectF, 2, 1.0f);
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
        wge wgeVar = null;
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
            wu9 wu9Var = this.g0;
            if (wu9Var != null && motionEvent.getY() < i5) {
                float l0 = l0();
                motionEvent.offsetLocation(-l0, 0.0f);
                boolean t = wu9Var.t(motionEvent);
                motionEvent.offsetLocation(l0, 0.0f);
                if (t) {
                    this.w0 = wu9Var;
                    this.x0 = l0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                che cheVar = this.d0;
                int childCount = cheVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    wge e = cheVar.e(i6);
                    if (e.b instanceof wu9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                wgeVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (wgeVar != null) {
                    this.w0 = (wu9) wgeVar.b;
                    this.x0 = wgeVar.b() - this.o0;
                    this.y0 = wgeVar.c() + i5;
                    this.w0.V.set(wgeVar.p - wgeVar.b(), wgeVar.q - wgeVar.c(), (wgeVar.p + wgeVar.k) - wgeVar.b(), (wgeVar.q + wgeVar.l) - wgeVar.c());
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
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.c = (l0() + i) - wu9Var.n();
            wu9Var.d = i2;
            wu9Var.e = i3;
        }
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            wge e = cheVar.e(i4);
            vge vgeVar = e.b;
            if (vgeVar instanceof wu9) {
                wu9 wu9Var2 = (wu9) vgeVar;
                wu9Var2.c = ((e.b() + i) - this.o0) - wu9Var2.n();
                wu9Var2.d = e.c() + this.h0 + i2;
                wu9Var2.e = i3;
            }
        }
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
            this.p0.setStrokeWidth(nm.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(nm.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        xu9 xu9Var = this.a;
        if (xu9Var.D()) {
            i = yle.dl;
        } else {
            i = yle.cl;
        }
        int u0 = yle.u0(i, xu9Var.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (xu9Var.D()) {
            i2 = yle.bl;
        } else {
            i2 = yle.al;
        }
        paint3.setColor(yle.u0(i2, xu9Var.D));
        this.s0.setColor(167772160);
    }

    @Override
    public final vge k(ikc ikcVar, int i) {
        Layout.Alignment alignment;
        if (ikcVar == null) {
            return null;
        }
        int Q = xu9.Q(0, 14);
        TL_iv.RichText richText = ikcVar.text;
        xu9 xu9Var = this.a;
        SpannableStringBuilder l = xu9Var.l(richText, Q);
        if (ikcVar.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (ikcVar.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        wu9 wu9Var = new wu9(xu9Var, l, i, alignment);
        wu9Var.r = true;
        return wu9Var;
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
        tt9.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                wu9 wu9Var = (wu9) arrayList.get(i);
                if (wu9Var != null && (staticLayout = wu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        wu9 wu9Var = this.g0;
        if (wu9Var == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = wu9Var.h;
        int i3 = wu9Var.f;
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
        wge e;
        int i3;
        che cheVar;
        int i4;
        int i5;
        cl2 cl2Var;
        wu9 wu9Var;
        jn jnVar;
        jn jnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        wu9 wu9Var2 = this.g0;
        if (wu9Var2 != null && (jnVar2 = wu9Var2.I) != null && !jnVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            nn.drawAnimatedEmojis(canvas, wu9Var2.b, wu9Var2.I, 0.0f, wu9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                jn jnVar3 = ((wu9) arrayList.get(i6)).I;
                if (jnVar3 != null && !jnVar3.a.isEmpty()) {
                    xu9 xu9Var = this.a;
                    int i7 = xu9Var.S;
                    cl2 cl2Var2 = xu9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    che cheVar2 = this.d0;
                    int childCount = cheVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        vge vgeVar = cheVar2.e(i8).b;
                        if ((vgeVar instanceof wu9) && (jnVar = (wu9Var = (wu9) vgeVar).I) != null && !jnVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            cheVar = cheVar2;
                            i4 = childCount;
                            i5 = i8;
                            cl2Var = cl2Var2;
                            i3 = saveLayerAlpha;
                            nn.drawAnimatedEmojis(canvas, wu9Var.b, wu9Var.I, 0.0f, wu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            cheVar = cheVar2;
                            i4 = childCount;
                            i5 = i8;
                            cl2Var = cl2Var2;
                        }
                        i8 = i5 + 1;
                        cl2Var2 = cl2Var;
                        cheVar2 = cheVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    cl2 cl2Var3 = cl2Var2;
                    canvas.restore();
                    RectF rectF = nm.P;
                    rectF.set(-xu9Var.S, 0.0f, nm.M(12.0f) + i, this.m0);
                    cl2Var3.l(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
                    cl2Var3.l(canvas, rectF, 2, 1.0f);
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
        lu9 lu9Var;
        float f;
        int i3;
        che cheVar;
        int i4;
        int i5;
        int i6;
        float f2;
        mq7 mq7Var = this.O;
        if (mq7Var != null && mq7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && mq7Var.d((kq7) arrayList.get(0)) >= 0) {
                float c = mq7Var.c((kq7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                wu9 wu9Var = this.g0;
                if (wu9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    wu9Var.d(canvas, wu9Var.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                xu9 xu9Var = this.a;
                int i7 = xu9Var.S;
                cl2 cl2Var = xu9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                che cheVar2 = this.d0;
                int childCount = cheVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    wge e = cheVar2.e(i8);
                    if (i9 < arrayList.size() && ((lu9) arrayList.get(i9)).b == e) {
                        lu9Var = (lu9) arrayList.get(i9);
                        i9++;
                    } else {
                        lu9Var = null;
                    }
                    int i10 = i9;
                    if (lu9Var == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!mq7Var.i(lu9Var)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (mq7Var.g(lu9Var)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof wu9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                wu9 wu9Var2 = (wu9) e.b;
                                if (mq7Var.g(lu9Var)) {
                                    i6 = mq7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (mq7Var.g(lu9Var)) {
                                    f2 = mq7Var.f;
                                } else {
                                    f2 = f;
                                }
                                wu9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = mq7Var.c(lu9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    cheVar = cheVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    cheVar = cheVar2;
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
                                cheVar2 = cheVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        cheVar = cheVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        cheVar2 = cheVar;
                    }
                    cheVar = cheVar2;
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
                    cheVar2 = cheVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = nm.P;
                rectF.set(-xu9Var.S, f6, nm.M(12.0f) + i, this.m0);
                cl2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
                cl2Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        wge e;
        wu9 wu9Var;
        Rect rect = this.b;
        wu9 wu9Var2 = this.g0;
        if (wu9Var2 != null && wu9Var2.o(characterStyle, lt9Var)) {
            lt9Var.e = (l0() + rect.left) - wu9Var2.n();
            lt9Var.f = i + rect.top;
            return true;
        }
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vge vgeVar = cheVar.e(i2).b;
            if (vgeVar instanceof wu9) {
                if (((wu9) vgeVar).o(characterStyle, lt9Var)) {
                    lt9Var.e = ((e.b() + rect.left) - this.o0) - wu9Var.n();
                    lt9Var.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void i(vge vgeVar, int i) {
    }
}
