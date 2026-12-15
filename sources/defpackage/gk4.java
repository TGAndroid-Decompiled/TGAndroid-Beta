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
import org.telegram.tgnet.TLRPC;
public abstract class gk4 extends FrameLayout {
    public sp0 A0;
    public boolean B0;
    public float C0;
    public ValueAnimator D0;
    public boolean E;
    public yj3 E0;
    public boolean F;
    public yj3 F0;
    public final cv G;
    public rm0 G0;
    public final int H;
    private final Path H0;
    public final wh2 I;
    public final t82 J;
    public bk4 K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public float R;
    public int S;
    public int T;
    public int U;
    public final GradientDrawable V;
    public int W;
    public final ayb a;
    public int a0;
    public final TextPaint b;
    public int b0;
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
    public boolean j0;
    public final f73 k0;
    public final SparseIntArray l0;
    public final SparseIntArray m0;
    public boolean n;
    public final SparseIntArray n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public float r0;
    public boolean s;
    public int s0;
    public int t0;
    public final yj4 u0;
    public Drawable v0;
    public float w;
    public int w0;
    public float x;
    public final ex3 x0;
    public AnimatorSet y;
    public float y0;
    public final c30 z0;

    public gk4(Context context, ayb aybVar) {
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
        this.M = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.W = eyb.E8;
        this.a0 = eyb.C8;
        this.b0 = eyb.D8;
        this.c0 = eyb.F8;
        this.d0 = eyb.m8;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.k0 = f73.h;
        this.l0 = new SparseIntArray(5);
        this.m0 = new SparseIntArray(5);
        this.n0 = new SparseIntArray(5);
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.x0 = new ex3(this, (byte) 4);
        this.z0 = new c30(this, (byte) 3);
        this.H0 = new Path();
        this.a = aybVar;
        textPaint2.setTextSize(bm.O(11.0f));
        textPaint2.setTypeface(bm.o());
        textPaint.setTextSize(bm.O(14.0f));
        textPaint.setTypeface(bm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(bm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.V = gradientDrawable;
        float O = bm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(eyb.u0(this.W, aybVar));
        setHorizontalScrollBarEnabled(false);
        cv cvVar = new cv((byte) 19, context, this);
        this.G = cvVar;
        cvVar.setClipChildren(false);
        yj4 yj4Var = new yj4(this);
        this.u0 = yj4Var;
        yj4Var.C = false;
        cvVar.setItemAnimator(yj4Var);
        cvVar.setSelectorType(9);
        cvVar.setSelectorRadius(6);
        gzb.l(cvVar, 20, this.c0, aybVar);
        wh2 wh2Var = new wh2((ViewGroup) this, (byte) 1);
        this.I = wh2Var;
        cvVar.setLayoutManager(wh2Var);
        new z06(new fk4(this)).h(cvVar);
        int max = Math.max(0, bm.M(11.5f));
        this.H = max;
        cvVar.setPadding(max, 0, max, 0);
        cvVar.setClipToPadding(false);
        cvVar.setDrawSelectorBehind(true);
        t82 t82Var = new t82(this, context, (byte) 3);
        this.J = t82Var;
        t82Var.C(true);
        cvVar.setAdapter(t82Var);
        cvVar.setOnItemClickListener(new wj4(this));
        cvVar.setOnItemLongClickListener(new wj4(this));
        cvVar.setOnScrollListener(new br2(this, (byte) 12));
        cvVar.z2 = true;
        cvVar.setOverScrollMode(2);
        addView(cvVar, j3f.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        int i;
        if (this.C0 != f) {
            this.C0 = f;
            sp0 sp0Var = this.A0;
            if (sp0Var != null) {
                sp0Var.setAlpha(f);
                sp0 sp0Var2 = this.A0;
                if (f > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                sp0Var2.setVisibility(i);
                this.A0.setClickable(this.B0);
            }
            requestLayout();
            invalidate();
            yj3 yj3Var = this.F0;
            if (yj3Var != null) {
                yj3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.M == -1) {
            this.M = i;
        }
        this.l0.put(size, i);
        this.m0.put(size, i2);
        this.n0.put(i, size);
        int i3 = this.M;
        if (i3 != -1 && i3 == i) {
            this.L = size;
        }
        ck4 ck4Var = new ck4(this, i, str, false);
        ck4Var.e = false;
        ck4Var.f = false;
        this.N = qs9.v(24.0f, ck4Var.a(true), this.N);
        arrayList.add(ck4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.M == -1) {
            this.M = i;
        }
        this.l0.put(size, i);
        this.m0.put(size, i2);
        this.n0.put(i, size);
        int i3 = this.M;
        if (i3 != -1 && i3 == i) {
            this.L = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        ck4 ck4Var = new ck4(this, i, bb7.E5(ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        ck4Var.e = z2;
        ck4Var.f = z3;
        this.N = qs9.v(24.0f, ck4Var.a(true), this.N);
        arrayList2.add(ck4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.e0 = i;
        this.f0 = i2;
        this.g0 = i3;
        this.h0 = i5;
        this.c0 = i4;
        gzb.J(this.G, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.z0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new ak4(this, (byte) 1));
        this.y.start();
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk4.d():void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.H0);
        super.dispatchDraw(canvas);
        if (this.C0 > 0.0f && this.A0 != null) {
            int alpha = eyb.h0.getAlpha();
            eyb.h0.setAlpha((int) (alpha * this.C0));
            float top = this.A0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(bm.M(9.0f), top, getMeasuredWidth() - bm.M(9.0f), top, eyb.h0);
            eyb.h0.setAlpha(alpha);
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
        fh9 M;
        int i;
        int i2;
        float M2;
        float f4;
        float measuredWidth;
        boolean drawChild = super.drawChild(canvas, view, j);
        cv cvVar = this.G;
        if (view == cvVar) {
            getMeasuredHeight();
            int alpha = (int) (cvVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.V;
            gradientDrawable.setAlpha(alpha);
            if (!this.Q && this.S == -1) {
                fh9 M3 = cvVar.M(this.L);
                if (M3 != null) {
                    ek4 ek4Var = (ek4) M3.a;
                    if (ek4Var.a0) {
                        f4 = bm.U1(ek4Var.j0, ek4Var.d, ek4Var.y);
                    } else {
                        f4 = ek4Var.d;
                    }
                    f3 = Math.max(bm.M(16.0f), f4);
                    if (ek4Var.a0) {
                        measuredWidth = bm.U1(ek4Var.j0 + bm.M(20.0f), ek4Var.getMeasuredWidth(), ek4Var.y);
                    } else {
                        measuredWidth = ek4Var.getMeasuredWidth();
                    }
                    f2 = (int) ds1.y(measuredWidth, f3, 2.0f, ek4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            } else {
                int K0 = this.I.K0();
                if (K0 != -1 && (M = cvVar.M(K0)) != null) {
                    if (this.Q) {
                        i = this.s0;
                        i2 = this.L;
                    } else {
                        i = this.L;
                        i2 = this.S;
                    }
                    SparseIntArray sparseIntArray = this.q0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.o0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.p0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    if (this.O != 0) {
                        M2 = bm.M(12.0f) + bm.X1(this.R, i3, i4);
                    } else {
                        M2 = bm.M(12.0f) + (bm.X1(this.R, i3, i4) - (sparseIntArray.get(K0) - M.a.getLeft()));
                    }
                    f3 = bm.X1(this.R, i5, i6);
                    f2 = M2;
                } else {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(cvVar.getTranslationX(), 0.0f);
                canvas.scale(cvVar.getScaleX(), 1.0f, cvVar.getX() + cvVar.getPivotX(), cvVar.getPivotY());
                float f5 = this.O / f;
                int measuredHeight = ((cvVar.getMeasuredHeight() / 2) + cvVar.getTop()) - bm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - bm.M(12.5f)) - f5), measuredHeight, (int) (f2 + f3 + bm.M(12.5f) + f5), bm.M(28.0f) + measuredHeight);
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
            cvVar.m1();
            cvVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final ck4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((ck4) arrayList.get(i)).e) {
                    return (ck4) arrayList.get(i);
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
        return this.M;
    }

    public int getCurrentTabStableId() {
        return this.m0.get(this.L, -1);
    }

    public int getDefaultTabId() {
        ck4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.l0.get(0, 0);
    }

    public int getLastTabId() {
        return this.l0.get(getTabsCount() - 1, 0);
    }

    public eg9 getListView() {
        return this.G;
    }

    public int getSelectorColorKey() {
        return this.c0;
    }

    public Drawable getSelectorDrawable() {
        return this.V;
    }

    public eg9 getTabsContainer() {
        return this.G;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return bm.M(48.0f) * this.C0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.U != i && i >= 0 && i < arrayList.size()) {
            this.U = i;
            this.G.D0(i);
        }
    }

    public final void i(ck4 ck4Var, int i) {
        boolean z;
        if (ck4Var.f) {
            bk4 bk4Var = this.K;
            if (bk4Var != null) {
                bk4Var.O(ck4Var, false);
                return;
            }
            return;
        }
        int i2 = this.L;
        if (i2 < i) {
            z = true;
        } else {
            z = false;
        }
        this.U = -1;
        this.s0 = i2;
        this.t0 = this.M;
        this.L = i;
        this.M = ck4Var.a;
        boolean z2 = this.Q;
        ex3 ex3Var = this.x0;
        if (z2) {
            bm.r(ex3Var);
            this.Q = false;
        }
        this.r0 = 0.0f;
        this.R = 0.0f;
        this.Q = true;
        setEnabled(false);
        bm.g3(ex3Var, 16L);
        bk4 bk4Var2 = this.K;
        if (bk4Var2 != null) {
            bk4Var2.O(ck4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.n0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.S = i2;
                this.T = i;
            } else {
                this.S = -1;
                this.T = -1;
            }
            this.R = f;
            cv cvVar = this.G;
            cvVar.m1();
            cvVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.S = -1;
                this.T = -1;
                this.L = i2;
                this.M = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.m0.get(i2, -1) == i) {
                this.L = i2;
                this.M = this.l0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(yj3 yj3Var, yj3 yj3Var2) {
        this.E0 = yj3Var;
        this.F0 = yj3Var2;
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.B0 == z && (z2 || this.D0 == null)) {
            return;
        }
        this.B0 = z;
        if (z && this.A0 == null) {
            sp0 sp0Var = new sp0(this, getContext());
            this.A0 = sp0Var;
            addView(sp0Var, j3f.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.D0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.D0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.C0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new nd4(this, (byte) 4));
                this.D0.addListener(new ak4(this, (byte) 0));
                this.D0.setDuration(320L);
                this.D0.setInterpolator(f73.h);
                this.D0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            cv cvVar = this.G;
            if (i2 < cvVar.getChildCount()) {
                if (cvVar.getChildAt(i2) instanceof ek4) {
                    ek4 ek4Var = (ek4) cvVar.getChildAt(i2);
                    if (ek4Var.b.a == i) {
                        ek4Var.b(1.0f, 0);
                        try {
                            ek4Var.performHapticFeedback(3);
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
        SparseIntArray sparseIntArray = this.q0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.o0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.p0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.H;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((ck4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((ck4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.O / 2) + i);
            i += bm.M(24.0f) + a + this.O;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.i0 != i5) {
            this.i0 = i5;
            this.U = -1;
            if (this.Q) {
                bm.r(this.x0);
                this.Q = false;
                setEnabled(true);
                bk4 bk4Var = this.K;
                if (bk4Var != null) {
                    bk4Var.a(1.0f);
                }
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.H << 1);
            ck4 e = e();
            t82 t82Var = this.J;
            cv cvVar = this.G;
            if (e != null) {
                int i4 = 2131750766;
                e.b(ii6.M0(2131750766, null));
                int a = e.a(false);
                if (this.N > size) {
                    i4 = 2131750765;
                }
                e.b(ii6.M0(i4, null));
                int a2 = e.a(false) + (this.N - a);
                int i5 = this.O;
                if (a2 < size) {
                    i3 = (size - a2) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.O = i3;
                if (i5 != i3) {
                    this.F = true;
                    og9 itemAnimator = cvVar.getItemAnimator();
                    cvVar.setItemAnimator(null);
                    t82Var.f();
                    cvVar.setItemAnimator(itemAnimator);
                    this.F = false;
                }
                o();
                this.j0 = false;
            } else {
                int i6 = this.O;
                int i7 = this.P;
                if (i6 != i7) {
                    this.O = i7;
                    this.F = true;
                    og9 itemAnimator2 = cvVar.getItemAnimator();
                    cvVar.setItemAnimator(null);
                    t82Var.f();
                    cvVar.setItemAnimator(itemAnimator2);
                    this.F = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + bm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), 1073741824));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.H0.rewind();
        this.H0.addRoundRect(bm.M(9.0f), bm.M(9.0f), i - bm.M(9.0f), i2 - bm.M(9.0f), bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
    }

    @Override
    public final void requestLayout() {
        if (this.F) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.R = f;
        cv cvVar = this.G;
        cvVar.m1();
        cvVar.invalidate();
        invalidate();
        bk4 bk4Var = this.K;
        if (bk4Var != null) {
            bk4Var.a(f);
        }
    }

    public void setBlurredBackground(rm0 rm0Var) {
        this.G0 = rm0Var;
        setBackground(rm0Var);
    }

    public void setDelegate(bk4 bk4Var) {
        this.K = bk4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.P != i) {
            this.P = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        cv cvVar = this.G;
        cvVar.m1();
        cvVar.invalidate();
        this.J.f();
        invalidate();
        if (!this.n && this.E) {
            am7.a0(glc.t0).C1();
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = mj7.s1(glc.t0).T0();
            int size = T0.size();
            for (int i = 0; i < size; i++) {
                ri7 ri7Var = (ri7) T0.get(i);
                boolean d = ri7Var.d();
                ArrayList<Integer> arrayList = tL_messages_updateDialogFiltersOrder.order;
                if (d) {
                    arrayList.add(0);
                } else {
                    arrayList.add(Integer.valueOf(ri7Var.a));
                }
            }
            mj7.s1(glc.t0).q3();
            ConnectionsManager.getInstance(glc.t0).sendRequest(tL_messages_updateDialogFiltersOrder, new eh2((byte) 0));
            this.E = false;
        }
    }

    public void g() {
    }
}
