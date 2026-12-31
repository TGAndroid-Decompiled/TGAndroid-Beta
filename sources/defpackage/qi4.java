package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public abstract class qi4 extends FrameLayout {
    public final bt3 A0;
    public float B0;
    public final r30 C0;
    public xp0 D0;
    public boolean E0;
    public float F0;
    public ValueAnimator G0;
    public boolean H;
    public xi3 H0;
    public boolean I;
    public xi3 I0;
    public final pv J;
    public cn0 J0;
    public final int K;
    private final Path K0;
    public final wf2 L;
    public final st M;
    public li4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final wue a;
    public int a0;
    public final TextPaint b;
    public final GradientDrawable b0;
    public final TextPaint c;
    public int c0;
    public final TextPaint d;
    public int d0;
    public final Paint e;
    public int e0;
    public PorterDuffColorFilter f;
    public int f0;
    public int g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public final t43 n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public final SparseIntArray r0;
    public boolean s;
    public final SparseIntArray s0;
    public final SparseIntArray t0;
    public float u0;
    public int v0;
    public float w;
    public int w0;
    public float x;
    public final ii4 x0;
    public AnimatorSet y;
    public Drawable y0;
    public int z0;

    public qi4(Context context, wue wueVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.d = textPaint3;
        this.e = new Paint(1);
        this.f = new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN);
        this.h = new ArrayList();
        this.P = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.c0 = ave.E8;
        this.d0 = ave.C8;
        this.e0 = ave.D8;
        this.f0 = ave.F8;
        this.g0 = ave.m8;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.n0 = t43.h;
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.r0 = new SparseIntArray(5);
        this.s0 = new SparseIntArray(5);
        this.t0 = new SparseIntArray(5);
        this.A0 = new bt3(this, (byte) 6);
        this.C0 = new r30(this, (byte) 3);
        this.K0 = new Path();
        this.a = wueVar;
        textPaint2.setTextSize(pm.O(11.0f));
        textPaint2.setTypeface(pm.o());
        textPaint.setTextSize(pm.O(14.0f));
        textPaint.setTypeface(pm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(pm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.b0 = gradientDrawable;
        float O = pm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(ave.u0(this.c0, wueVar));
        setHorizontalScrollBarEnabled(false);
        pv pvVar = new pv((byte) 18, context, this);
        this.J = pvVar;
        pvVar.setClipChildren(false);
        ii4 ii4Var = new ii4(this);
        this.x0 = ii4Var;
        ii4Var.C = false;
        pvVar.setItemAnimator(ii4Var);
        pvVar.setSelectorType(9);
        pvVar.setSelectorRadius(6);
        bwe.l(pvVar, 20, this.f0, wueVar);
        wf2 wf2Var = new wf2((ViewGroup) this, (byte) 1);
        this.L = wf2Var;
        pvVar.setLayoutManager(wf2Var);
        new cy5(new pi4(this)).h(pvVar);
        int max = Math.max(0, pm.M(11.5f));
        this.K = max;
        pvVar.setPadding(max, 0, max, 0);
        pvVar.setClipToPadding(false);
        pvVar.setDrawSelectorBehind(true);
        st stVar = new st((byte) 6, context, this);
        this.M = stVar;
        stVar.C(true);
        pvVar.setAdapter(stVar);
        pvVar.setOnItemClickListener(new gi4(this));
        pvVar.setOnItemLongClickListener(new gi4(this));
        pvVar.setOnScrollListener(new qo2(this, (byte) 13));
        pvVar.C2 = true;
        pvVar.setOverScrollMode(2);
        addView(pvVar, g2i.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        int i;
        if (this.F0 != f) {
            this.F0 = f;
            xp0 xp0Var = this.D0;
            if (xp0Var != null) {
                xp0Var.setAlpha(f);
                xp0 xp0Var2 = this.D0;
                if (f > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                xp0Var2.setVisibility(i);
                this.D0.setClickable(this.E0);
            }
            requestLayout();
            invalidate();
            xi3 xi3Var = this.I0;
            if (xi3Var != null) {
                xi3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        mi4 mi4Var = new mi4(this, i, str, false);
        mi4Var.e = false;
        mi4Var.f = false;
        this.Q = dd8.v(24.0f, mi4Var.a(true), this.Q);
        arrayList.add(mi4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        mi4 mi4Var = new mi4(this, i, z77.Q5(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        mi4Var.e = z2;
        mi4Var.f = z3;
        this.Q = dd8.v(24.0f, mi4Var.a(true), this.Q);
        arrayList2.add(mi4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h0 = i;
        this.i0 = i2;
        this.j0 = i3;
        this.k0 = i5;
        this.f0 = i4;
        bwe.J(this.J, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.C0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new ki4(this, (byte) 1));
        this.y.start();
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi4.d():void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.K0);
        super.dispatchDraw(canvas);
        if (this.F0 > 0.0f && this.D0 != null) {
            int alpha = ave.h0.getAlpha();
            ave.h0.setAlpha((int) (alpha * this.F0));
            float top = this.D0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(pm.M(9.0f), top, getMeasuredWidth() - pm.M(9.0f), top, ave.h0);
            ave.h0.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float f;
        float f2;
        float f3;
        rc9 N;
        int i;
        int i2;
        float M;
        float f4;
        float measuredWidth;
        boolean drawChild = super.drawChild(canvas, view, j);
        pv pvVar = this.J;
        if (view == pvVar) {
            getMeasuredHeight();
            int alpha = (int) (pvVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.b0;
            gradientDrawable.setAlpha(alpha);
            if (!this.T && this.V == -1) {
                rc9 N2 = pvVar.N(this.O);
                if (N2 != null) {
                    oi4 oi4Var = (oi4) N2.a;
                    if (oi4Var.d0) {
                        f4 = pm.V1(oi4Var.m0, oi4Var.d, oi4Var.y);
                    } else {
                        f4 = oi4Var.d;
                    }
                    f3 = Math.max(pm.M(16.0f), f4);
                    if (oi4Var.d0) {
                        measuredWidth = pm.V1(oi4Var.m0 + pm.M(20.0f), oi4Var.getMeasuredWidth(), oi4Var.y);
                    } else {
                        measuredWidth = oi4Var.getMeasuredWidth();
                    }
                    f2 = (int) vp1.x(measuredWidth, f3, 2.0f, oi4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            } else {
                int K0 = this.L.K0();
                if (K0 != -1 && (N = pvVar.N(K0)) != null) {
                    if (this.T) {
                        i = this.v0;
                        i2 = this.O;
                    } else {
                        i = this.O;
                        i2 = this.V;
                    }
                    SparseIntArray sparseIntArray = this.t0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.r0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.s0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    if (this.R != 0) {
                        M = pm.M(12.0f) + pm.Y1(this.U, i3, i4);
                    } else {
                        M = pm.M(12.0f) + (pm.Y1(this.U, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    f3 = pm.Y1(this.U, i5, i6);
                    f2 = M;
                } else {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(pvVar.getTranslationX(), 0.0f);
                canvas.scale(pvVar.getScaleX(), 1.0f, pvVar.getX() + pvVar.getPivotX(), pvVar.getPivotY());
                float f5 = this.R / f;
                int measuredHeight = ((pvVar.getMeasuredHeight() / 2) + pvVar.getTop()) - pm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - pm.M(12.5f)) - f5), measuredHeight, (int) (f2 + f3 + pm.M(12.5f) + f5), pm.M(28.0f) + measuredHeight);
                gradientDrawable.setAlpha(31);
                gradientDrawable.draw(canvas);
                canvas.restore();
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = Math.min(17L, elapsedRealtime - this.r);
        this.r = elapsedRealtime;
        boolean z2 = this.n;
        boolean z3 = false;
        boolean z4 = true;
        if (z2 || this.w != 0.0f) {
            boolean z5 = this.s;
            float f6 = this.w;
            if (z5) {
                if (f6 <= 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                float f7 = (((float) min) / 420.0f) + f6;
                this.w = f7;
                if (!z2 && z && f7 >= 0.0f) {
                    this.w = 0.0f;
                    f7 = 0.0f;
                }
                if (f7 >= 1.0f) {
                    this.w = 1.0f;
                    this.s = false;
                }
            } else {
                if (f6 >= 0.0f) {
                    z3 = true;
                }
                float f8 = f6 - (((float) min) / 420.0f);
                this.w = f8;
                if (!z2 && z3 && f8 <= 0.0f) {
                    this.w = 0.0f;
                    f8 = 0.0f;
                }
                if (f8 <= -1.0f) {
                    this.w = -1.0f;
                    this.s = true;
                }
            }
            z3 = true;
        }
        if (z2) {
            float f9 = this.x;
            if (f9 < 1.0f) {
                float f10 = (((float) min) / 180.0f) + f9;
                this.x = f10;
                if (f10 > 1.0f) {
                    this.x = 1.0f;
                }
            }
            z4 = z3;
        } else {
            if (!z2) {
                float f11 = this.x;
                if (f11 > 0.0f) {
                    float f12 = f11 - (((float) min) / 180.0f);
                    this.x = f12;
                    if (f12 < 0.0f) {
                        this.x = 0.0f;
                    }
                }
            }
            z4 = z3;
        }
        if (z4) {
            pvVar.n1();
            pvVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final mi4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((mi4) arrayList.get(i)).e) {
                    return (mi4) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void f(ValueAnimator valueAnimator) {
        setUnreadOnlyBannerProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getCurrentTabId() {
        return this.P;
    }

    public int getCurrentTabStableId() {
        return this.p0.get(this.O, -1);
    }

    public int getDefaultTabId() {
        mi4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.o0.get(0, 0);
    }

    public int getLastTabId() {
        return this.o0.get(getTabsCount() - 1, 0);
    }

    public rb9 getListView() {
        return this.J;
    }

    public int getSelectorColorKey() {
        return this.f0;
    }

    public Drawable getSelectorDrawable() {
        return this.b0;
    }

    public rb9 getTabsContainer() {
        return this.J;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return pm.M(48.0f) * this.F0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.a0 != i && i >= 0 && i < arrayList.size()) {
            this.a0 = i;
            this.J.E0(i);
        }
    }

    public final void i(mi4 mi4Var, int i) {
        boolean z;
        if (mi4Var.f) {
            li4 li4Var = this.N;
            if (li4Var != null) {
                li4Var.C0(mi4Var, false);
                return;
            }
            return;
        }
        int i2 = this.O;
        if (i2 < i) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = -1;
        this.v0 = i2;
        this.w0 = this.P;
        this.O = i;
        this.P = mi4Var.a;
        boolean z2 = this.T;
        bt3 bt3Var = this.A0;
        if (z2) {
            pm.r(bt3Var);
            this.T = false;
        }
        this.u0 = 0.0f;
        this.U = 0.0f;
        this.T = true;
        setEnabled(false);
        pm.i3(bt3Var, 16L);
        li4 li4Var2 = this.N;
        if (li4Var2 != null) {
            li4Var2.C0(mi4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.q0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.V = i2;
                this.W = i;
            } else {
                this.V = -1;
                this.W = -1;
            }
            this.U = f;
            pv pvVar = this.J;
            pvVar.n1();
            pvVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.V = -1;
                this.W = -1;
                this.O = i2;
                this.P = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.p0.get(i2, -1) == i) {
                this.O = i2;
                this.P = this.o0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(xi3 xi3Var, xi3 xi3Var2) {
        this.H0 = xi3Var;
        this.I0 = xi3Var2;
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.E0 == z && (z2 || this.G0 == null)) {
            return;
        }
        this.E0 = z;
        if (z && this.D0 == null) {
            xp0 xp0Var = new xp0(this, getContext());
            this.D0 = xp0Var;
            addView(xp0Var, g2i.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.G0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.F0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new nb4(this, (byte) 6));
                this.G0.addListener(new ki4(this, (byte) 0));
                this.G0.setDuration(320L);
                this.G0.setInterpolator(t43.h);
                this.G0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            pv pvVar = this.J;
            if (i2 < pvVar.getChildCount()) {
                if (pvVar.getChildAt(i2) instanceof oi4) {
                    oi4 oi4Var = (oi4) pvVar.getChildAt(i2);
                    if (oi4Var.b.a == i) {
                        oi4Var.b(1.0f, 0);
                        try {
                            oi4Var.performHapticFeedback(3);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void o() {
        SparseIntArray sparseIntArray = this.t0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.r0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.s0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.K;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((mi4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((mi4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.R / 2) + i);
            i += pm.M(24.0f) + a + this.R;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.l0 != i5) {
            this.l0 = i5;
            this.a0 = -1;
            if (this.T) {
                pm.r(this.A0);
                this.T = false;
                setEnabled(true);
                li4 li4Var = this.N;
                if (li4Var != null) {
                    li4Var.a(1.0f);
                }
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.K << 1);
            mi4 e = e();
            st stVar = this.M;
            pv pvVar = this.J;
            if (e != null) {
                int i4 = 2131750730;
                e.b(rf6.M0(2131750730, null));
                int a = e.a(false);
                if (this.Q > size) {
                    i4 = 2131750729;
                }
                e.b(rf6.M0(i4, null));
                int a2 = e.a(false) + (this.Q - a);
                int i5 = this.R;
                if (a2 < size) {
                    i3 = (size - a2) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.R = i3;
                if (i5 != i3) {
                    this.I = true;
                    ac9 itemAnimator = pvVar.getItemAnimator();
                    pvVar.setItemAnimator(null);
                    stVar.f();
                    pvVar.setItemAnimator(itemAnimator);
                    this.I = false;
                }
                o();
                this.m0 = false;
            } else {
                int i6 = this.R;
                int i7 = this.S;
                if (i6 != i7) {
                    this.R = i7;
                    this.I = true;
                    ac9 itemAnimator2 = pvVar.getItemAnimator();
                    pvVar.setItemAnimator(null);
                    stVar.f();
                    pvVar.setItemAnimator(itemAnimator2);
                    this.I = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + pm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), 1073741824));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K0.rewind();
        this.K0.addRoundRect(pm.M(9.0f), pm.M(9.0f), i - pm.M(9.0f), i2 - pm.M(9.0f), pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.U = f;
        pv pvVar = this.J;
        pvVar.n1();
        pvVar.invalidate();
        invalidate();
        li4 li4Var = this.N;
        if (li4Var != null) {
            li4Var.a(f);
        }
    }

    public void setBlurredBackground(cn0 cn0Var) {
        this.J0 = cn0Var;
        setBackground(cn0Var);
    }

    public void setDelegate(li4 li4Var) {
        this.N = li4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.S != i) {
            this.S = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        pv pvVar = this.J;
        pvVar.n1();
        pvVar.invalidate();
        this.M.f();
        invalidate();
        if (!this.n && this.H) {
            wi7.c0(zhf.w0).E1();
            ege egeVar = new ege();
            ArrayList V0 = gg7.w1(zhf.w0).V0();
            int size = V0.size();
            for (int i = 0; i < size; i++) {
                mf7 mf7Var = (mf7) V0.get(i);
                boolean d = mf7Var.d();
                ArrayList<Integer> arrayList = egeVar.order;
                if (d) {
                    arrayList.add(0);
                } else {
                    arrayList.add(Integer.valueOf(mf7Var.a));
                }
            }
            gg7.w1(zhf.w0).t3();
            ConnectionsManager.getInstance(zhf.w0).sendRequest(egeVar, new mf1((byte) 2));
            this.H = false;
        }
    }

    public void g() {
    }
}
