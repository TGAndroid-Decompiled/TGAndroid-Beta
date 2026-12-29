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
public abstract class cl4 extends FrameLayout {
    public final ru3 A0;
    public float B0;
    public final w30 C0;
    public fq0 D0;
    public boolean E0;
    public float F0;
    public ValueAnimator G0;
    public boolean H;
    public ok3 H0;
    public boolean I;
    public ok3 I0;
    public final ov J;
    public in0 J0;
    public final int K;
    private final Path K0;
    public final jh2 L;
    public final n82 M;
    public wk4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final ule a;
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
    public final i63 n0;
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
    public final tk4 x0;
    public AnimatorSet y;
    public Drawable y0;
    public int z0;

    public cl4(Context context, ule uleVar) {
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
        this.c0 = yle.E8;
        this.d0 = yle.C8;
        this.e0 = yle.D8;
        this.f0 = yle.F8;
        this.g0 = yle.m8;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.n0 = i63.h;
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.r0 = new SparseIntArray(5);
        this.s0 = new SparseIntArray(5);
        this.t0 = new SparseIntArray(5);
        this.A0 = new ru3(this, (byte) 6);
        this.C0 = new w30(this, (byte) 3);
        this.K0 = new Path();
        this.a = uleVar;
        textPaint2.setTextSize(nm.O(11.0f));
        textPaint2.setTypeface(nm.o());
        textPaint.setTextSize(nm.O(14.0f));
        textPaint.setTypeface(nm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(nm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.b0 = gradientDrawable;
        float O = nm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(yle.u0(this.c0, uleVar));
        setHorizontalScrollBarEnabled(false);
        ov ovVar = new ov((byte) 18, context, this);
        this.J = ovVar;
        ovVar.setClipChildren(false);
        tk4 tk4Var = new tk4(this);
        this.x0 = tk4Var;
        tk4Var.C = false;
        ovVar.setItemAnimator(tk4Var);
        ovVar.setSelectorType(9);
        ovVar.setSelectorRadius(6);
        ane.l(ovVar, 20, this.f0, uleVar);
        jh2 jh2Var = new jh2((ViewGroup) this, (byte) 1);
        this.L = jh2Var;
        ovVar.setLayoutManager(jh2Var);
        new n16(new bl4(this)).h(ovVar);
        int max = Math.max(0, nm.M(11.5f));
        this.K = max;
        ovVar.setPadding(max, 0, max, 0);
        ovVar.setClipToPadding(false);
        ovVar.setDrawSelectorBehind(true);
        n82 n82Var = new n82(this, context, (byte) 5);
        this.M = n82Var;
        n82Var.C(true);
        ovVar.setAdapter(n82Var);
        ovVar.setOnItemClickListener(new rk4(this));
        ovVar.setOnItemLongClickListener(new rk4(this));
        ovVar.setOnScrollListener(new fq2(this, (byte) 13));
        ovVar.C2 = true;
        ovVar.setOverScrollMode(2);
        addView(ovVar, euh.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        int i;
        if (this.F0 != f) {
            this.F0 = f;
            fq0 fq0Var = this.D0;
            if (fq0Var != null) {
                fq0Var.setAlpha(f);
                fq0 fq0Var2 = this.D0;
                if (f > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                fq0Var2.setVisibility(i);
                this.D0.setClickable(this.E0);
            }
            requestLayout();
            invalidate();
            ok3 ok3Var = this.I0;
            if (ok3Var != null) {
                ok3Var.run();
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
        xk4 xk4Var = new xk4(this, i, str, false);
        xk4Var.e = false;
        xk4Var.f = false;
        this.Q = y69.v(24.0f, xk4Var.a(true), this.Q);
        arrayList.add(xk4Var);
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
        xk4 xk4Var = new xk4(this, i, dc7.Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        xk4Var.e = z2;
        xk4Var.f = z3;
        this.Q = y69.v(24.0f, xk4Var.a(true), this.Q);
        arrayList2.add(xk4Var);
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
        ane.J(this.J, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.C0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new vk4(this, (byte) 1));
        this.y.start();
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl4.d():void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.K0);
        super.dispatchDraw(canvas);
        if (this.F0 > 0.0f && this.D0 != null) {
            int alpha = yle.h0.getAlpha();
            yle.h0.setAlpha((int) (alpha * this.F0));
            float top = this.D0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(nm.M(9.0f), top, getMeasuredWidth() - nm.M(9.0f), top, yle.h0);
            yle.h0.setAlpha(alpha);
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
        ci9 N;
        int i;
        int i2;
        float M;
        float f4;
        float measuredWidth;
        boolean drawChild = super.drawChild(canvas, view, j);
        ov ovVar = this.J;
        if (view == ovVar) {
            getMeasuredHeight();
            int alpha = (int) (ovVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.b0;
            gradientDrawable.setAlpha(alpha);
            if (!this.T && this.V == -1) {
                ci9 N2 = ovVar.N(this.O);
                if (N2 != null) {
                    zk4 zk4Var = (zk4) N2.a;
                    if (zk4Var.d0) {
                        f4 = nm.V1(zk4Var.m0, zk4Var.d, zk4Var.y);
                    } else {
                        f4 = zk4Var.d;
                    }
                    f3 = Math.max(nm.M(16.0f), f4);
                    if (zk4Var.d0) {
                        measuredWidth = nm.V1(zk4Var.m0 + nm.M(20.0f), zk4Var.getMeasuredWidth(), zk4Var.y);
                    } else {
                        measuredWidth = zk4Var.getMeasuredWidth();
                    }
                    f2 = (int) oq1.x(measuredWidth, f3, 2.0f, zk4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            } else {
                int K0 = this.L.K0();
                if (K0 != -1 && (N = ovVar.N(K0)) != null) {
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
                        M = nm.M(12.0f) + nm.Y1(this.U, i3, i4);
                    } else {
                        M = nm.M(12.0f) + (nm.Y1(this.U, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    f3 = nm.Y1(this.U, i5, i6);
                    f2 = M;
                } else {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(ovVar.getTranslationX(), 0.0f);
                canvas.scale(ovVar.getScaleX(), 1.0f, ovVar.getX() + ovVar.getPivotX(), ovVar.getPivotY());
                float f5 = this.R / f;
                int measuredHeight = ((ovVar.getMeasuredHeight() / 2) + ovVar.getTop()) - nm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - nm.M(12.5f)) - f5), measuredHeight, (int) (f2 + f3 + nm.M(12.5f) + f5), nm.M(28.0f) + measuredHeight);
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
            ovVar.n1();
            ovVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final xk4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((xk4) arrayList.get(i)).e) {
                    return (xk4) arrayList.get(i);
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
        xk4 e = e();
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

    public ch9 getListView() {
        return this.J;
    }

    public int getSelectorColorKey() {
        return this.f0;
    }

    public Drawable getSelectorDrawable() {
        return this.b0;
    }

    public ch9 getTabsContainer() {
        return this.J;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return nm.M(48.0f) * this.F0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.a0 != i && i >= 0 && i < arrayList.size()) {
            this.a0 = i;
            this.J.E0(i);
        }
    }

    public final void i(xk4 xk4Var, int i) {
        boolean z;
        if (xk4Var.f) {
            wk4 wk4Var = this.N;
            if (wk4Var != null) {
                wk4Var.r(xk4Var, false);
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
        this.P = xk4Var.a;
        boolean z2 = this.T;
        ru3 ru3Var = this.A0;
        if (z2) {
            nm.r(ru3Var);
            this.T = false;
        }
        this.u0 = 0.0f;
        this.U = 0.0f;
        this.T = true;
        setEnabled(false);
        nm.i3(ru3Var, 16L);
        wk4 wk4Var2 = this.N;
        if (wk4Var2 != null) {
            wk4Var2.r(xk4Var, z);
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
            ov ovVar = this.J;
            ovVar.n1();
            ovVar.invalidate();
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

    public final void l(ok3 ok3Var, ok3 ok3Var2) {
        this.H0 = ok3Var;
        this.I0 = ok3Var2;
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.E0 == z && (z2 || this.G0 == null)) {
            return;
        }
        this.E0 = z;
        if (z && this.D0 == null) {
            fq0 fq0Var = new fq0(this, getContext());
            this.D0 = fq0Var;
            addView(fq0Var, euh.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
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
                ofFloat.addUpdateListener(new od4(this, (byte) 6));
                this.G0.addListener(new vk4(this, (byte) 0));
                this.G0.setDuration(320L);
                this.G0.setInterpolator(i63.h);
                this.G0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            ov ovVar = this.J;
            if (i2 < ovVar.getChildCount()) {
                if (ovVar.getChildAt(i2) instanceof zk4) {
                    zk4 zk4Var = (zk4) ovVar.getChildAt(i2);
                    if (zk4Var.b.a == i) {
                        zk4Var.b(1.0f, 0);
                        try {
                            zk4Var.performHapticFeedback(3);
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
            int a = ((xk4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((xk4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.R / 2) + i);
            i += nm.M(24.0f) + a + this.R;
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
                nm.r(this.A0);
                this.T = false;
                setEnabled(true);
                wk4 wk4Var = this.N;
                if (wk4Var != null) {
                    wk4Var.a(1.0f);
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
            xk4 e = e();
            n82 n82Var = this.M;
            ov ovVar = this.J;
            if (e != null) {
                int i4 = 2131750730;
                e.b(fj6.M0(2131750730, null));
                int a = e.a(false);
                if (this.Q > size) {
                    i4 = 2131750729;
                }
                e.b(fj6.M0(i4, null));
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
                    lh9 itemAnimator = ovVar.getItemAnimator();
                    ovVar.setItemAnimator(null);
                    n82Var.f();
                    ovVar.setItemAnimator(itemAnimator);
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
                    lh9 itemAnimator2 = ovVar.getItemAnimator();
                    ovVar.setItemAnimator(null);
                    n82Var.f();
                    ovVar.setItemAnimator(itemAnimator2);
                    this.I = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + nm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), 1073741824));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K0.rewind();
        this.K0.addRoundRect(nm.M(9.0f), nm.M(9.0f), i - nm.M(9.0f), i2 - nm.M(9.0f), nm.M(16.0f), nm.M(16.0f), Path.Direction.CW);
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
        ov ovVar = this.J;
        ovVar.n1();
        ovVar.invalidate();
        invalidate();
        wk4 wk4Var = this.N;
        if (wk4Var != null) {
            wk4Var.a(f);
        }
    }

    public void setBlurredBackground(in0 in0Var) {
        this.J0 = in0Var;
        setBackground(in0Var);
    }

    public void setDelegate(wk4 wk4Var) {
        this.N = wk4Var;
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
        ov ovVar = this.J;
        ovVar.n1();
        ovVar.invalidate();
        this.M.f();
        invalidate();
        if (!this.n && this.H) {
            cn7.c0(t9f.w0).E1();
            d7e d7eVar = new d7e();
            ArrayList V0 = mk7.w1(t9f.w0).V0();
            int size = V0.size();
            for (int i = 0; i < size; i++) {
                sj7 sj7Var = (sj7) V0.get(i);
                boolean d = sj7Var.d();
                ArrayList<Integer> arrayList = d7eVar.order;
                if (d) {
                    arrayList.add(0);
                } else {
                    arrayList.add(Integer.valueOf(sj7Var.a));
                }
            }
            mk7.w1(t9f.w0).t3();
            ConnectionsManager.getInstance(t9f.w0).sendRequest(d7eVar, new bg1((byte) 2));
            this.H = false;
        }
    }

    public void g() {
    }
}
