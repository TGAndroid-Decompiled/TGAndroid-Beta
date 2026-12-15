package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
public class dg9 extends RecyclerView implements hp5 {
    public static int[] a3;
    public static boolean b3;
    public static final Method c3;
    public static final Paint d3;
    private static final Path e3;
    public static final float[] f3;
    public boolean A1;
    public int A2;
    public int B1;
    public boolean B2;
    public wv9 C1;
    public boolean C2;
    public int D1;
    public final gd7 D2;
    public View E1;
    public final iw3 E2;
    public final Rect F1;
    public Matrix F2;
    public boolean G1;
    public boolean G2;
    public int H1;
    public pf9 H2;
    public boolean I1;
    public ymc I2;
    public boolean J1;
    public ymc J2;
    public boolean K1;
    public vmc K2;
    public xl4 L1;
    public ArrayList L2;
    public View M1;
    public float M2;
    public int N1;
    public float[] N2;
    public boolean O1;
    public float[] O2;
    public boolean P1;
    public int P2;
    public boolean Q1;
    public boolean Q2;
    public vf9 R1;
    public int R2;
    public boolean S1;
    public jl0 S2;
    public boolean T0;
    public of9 T1;
    public boolean T2;
    public rf9 U0;
    public i49 U1;
    public boolean U2;
    public sf9 V0;
    public boolean V1;
    public bg9 V2;
    public tf9 W0;
    public boolean W1;
    public int W2;
    public uf9 X0;
    public boolean X1;
    public boolean X2;
    public boolean Y0;
    public boolean Y1;
    public ArrayList Y2;
    public ug9 Z0;
    public int Z1;
    private final Path Z2;
    public qf9 a1;
    public int a2;
    public View b1;
    public int b2;
    public s86 c1;
    public boolean c2;
    public ax4 d1;
    public boolean d2;
    public kf9 e1;
    public int e2;
    public yf9 f1;
    public int f2;
    public boolean g1;
    public c64 g2;
    public boolean h1;
    public boolean h2;
    public boolean i1;
    public boolean i2;
    public boolean j1;
    public float j2;
    public Drawable k1;
    public float k2;
    public float l1;
    public int[] l2;
    public float m1;
    public hf9 m2;
    public long n1;
    public fw2 n2;
    public ArrayList o1;
    public final yxb o2;
    public ArrayList p1;
    public boolean p2;
    public View q1;
    public final ey1 q2;
    public int r1;
    public boolean r2;
    public int s1;
    public final ec5 s2;
    public int t1;
    public Paint t2;
    public int u1;
    public boolean u2;
    public int v1;
    public int v2;
    public boolean w1;
    public dz4 w2;
    public int x1;
    public int x2;
    public boolean y1;
    public int y2;
    public boolean z1;
    public boolean z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        c3 = method;
        d3 = new Paint(1);
        new Paint(1);
        e3 = new Path();
        f3 = new float[8];
    }

    public dg9(Context context, yxb yxbVar) {
        super(context);
        this.T0 = true;
        this.j1 = true;
        this.r1 = -1;
        this.s1 = -1;
        this.y1 = false;
        this.z1 = true;
        this.B1 = 2;
        this.F1 = new Rect();
        this.H1 = -1;
        this.S1 = true;
        this.j2 = Float.MAX_VALUE;
        this.k2 = Float.MAX_VALUE;
        this.p2 = true;
        this.q2 = new ey1();
        this.r2 = true;
        this.s2 = new ec5(this, (byte) 2);
        this.D2 = new gd7(this, (byte) 13);
        this.T2 = true;
        this.V2 = bg9.a;
        this.W2 = cyb.U6;
        this.Z2 = new Path();
        this.o2 = yxbVar;
        iw3 iw3Var = new iw3();
        this.E2 = iw3Var;
        setEdgeEffectFactory(iw3Var);
        ezb.l(this, 21, cyb.m8, yxbVar);
        ezb.l(this, 20, cyb.c6, yxbVar);
        try {
            if (!b3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                a3 = iArr;
                if (iArr == null) {
                    a3 = new int[0];
                }
                b3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(a3);
            Method method = c3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            bg4.g(th, true);
        }
        super.setOnScrollListener(new zo7(this, (byte) 12));
        this.F.add(new t06(this, context));
    }

    public static float C1(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getTop();
        }
        return view.getY();
    }

    public static float M0(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getBottom();
        }
        return view.getY() + view.getHeight();
    }

    public static void U0(Canvas canvas, RectF rectF, float f, float f2, float f4, yxb yxbVar) {
        Paint paint = d3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(cyb.p1(f4, cyb.u0(cyb.X5, yxbVar)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
        } else if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Path path = e3;
            path.rewind();
            float[] fArr = f3;
            fArr[3] = f;
            fArr[2] = f;
            fArr[1] = f;
            fArr[0] = f;
            fArr[7] = f2;
            fArr[6] = f2;
            fArr[5] = f2;
            fArr[4] = f2;
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(path, paint);
        }
    }

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public final void A1(ymc ymcVar, ymc ymcVar2, int i, float f, boolean z) {
        x78 x78Var = new x78(this, (byte) 27);
        ezb.l(this, 20, cyb.d6, this.o2);
        this.I2 = ymcVar;
        this.J2 = ymcVar2;
        this.P2 = i;
        this.Q2 = z;
        this.M2 = f;
        this.N2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.O2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.K2 = x78Var;
        this.X2 = false;
        l1();
    }

    public boolean B1(View view) {
        return true;
    }

    public boolean D1() {
        return this.H;
    }

    public final void E1() {
        kf9 kf9Var = this.e1;
        if (kf9Var != null) {
            kf9Var.updateColors();
        }
    }

    public final void F1() {
        wv9 wv9Var = this.C1;
        if (wv9Var != null && wv9Var.isStateful()) {
            if (this.M1 != null) {
                if (this.C1.setState(getDrawableStateForSelector())) {
                    invalidateDrawable(this.C1);
                }
            } else if (this.U1 == null) {
                this.C1.setState(StateSet.NOTHING);
            }
        }
    }

    @Override
    public final View G(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof yd2) && !(childAt instanceof lm1)) || childAt.getVisibility() != 4) {
                    if (i == 0) {
                        f4 = childAt.getTranslationX();
                        f5 = childAt.getTranslationY();
                    } else {
                        f4 = 0.0f;
                        f5 = 0.0f;
                    }
                    if (f >= childAt.getLeft() + f4 && f <= childAt.getRight() + f4 && f2 >= childAt.getTop() + f5 && f2 <= childAt.getBottom() + f5) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final void H0() {
        try {
            super.H0();
        } catch (NullPointerException unused) {
        }
    }

    public final void I0(Runnable runnable) {
        this.E2.b.add(new gw3(runnable, (byte) 2));
    }

    public final void J0(cqa cqaVar, FrameLayout.LayoutParams layoutParams) {
        s86 s86Var = this.c1;
        if (s86Var == null) {
            s86Var = new s86((byte) 17, getContext(), this);
            this.c1 = s86Var;
        }
        s86Var.addView(cqaVar, layoutParams);
    }

    public boolean K0(float f) {
        return true;
    }

    public boolean L0(View view) {
        return true;
    }

    public boolean N0(View view, float f, float f2) {
        return true;
    }

    public final void O0(boolean z) {
        ax4 ax4Var = this.d1;
        if (ax4Var != null) {
            bm.r(ax4Var);
            this.d1 = null;
        }
        View view = this.M1;
        if (view != null) {
            if (z) {
                r1(view, 0.0f, 0.0f, false);
            }
            this.M1 = null;
            u1(view, null);
        }
        this.F1.setEmpty();
        vf9 vf9Var = this.R1;
        if (vf9Var != null) {
            bm.r(vf9Var);
            this.R1 = null;
        }
        this.O1 = false;
    }

    public void P0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            og9 a0 = a0(i);
            if ((a0 instanceof hp5) && ((a0 != this.H2 && a0 != this.S2) || this.G2)) {
                ((hp5) a0).e(canvas, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                this.B2 = true;
                n(canvas, childAt, j);
                this.B2 = false;
            }
        }
    }

    public final void Q0(boolean z) {
        int i;
        if (!this.h1) {
            int i2 = 0;
            if (getAdapter() != null && this.b1 != null) {
                boolean Y0 = Y0();
                if (Y0) {
                    i = 0;
                } else {
                    i = 8;
                }
                if (!this.X1 || !goa.c()) {
                    z = false;
                }
                if (z) {
                    if (this.A2 != i) {
                        this.A2 = i;
                        View view = this.b1;
                        if (i == 0) {
                            view.animate().setListener(null).cancel();
                            if (this.b1.getVisibility() == 8) {
                                this.b1.setVisibility(0);
                                this.b1.setAlpha(0.0f);
                                if (this.Y1) {
                                    this.b1.setScaleX(0.7f);
                                    this.b1.setScaleY(0.7f);
                                }
                            }
                            this.b1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else if (view.getVisibility() != 8) {
                            ViewPropertyAnimator alpha = this.b1.animate().alpha(0.0f);
                            if (this.Y1) {
                                alpha.scaleY(0.7f).scaleX(0.7f);
                            }
                            alpha.setDuration(150L).setListener(new z09(this, (byte) 7)).start();
                        }
                    }
                } else {
                    this.A2 = i;
                    this.b1.setVisibility(i);
                    this.b1.setAlpha(1.0f);
                }
                if (this.z1) {
                    if (!g1() || !this.U2) {
                        if (Y0) {
                            i2 = 4;
                        }
                        if (getVisibility() != i2) {
                            setVisibility(i2);
                        }
                        this.V1 = true;
                    }
                }
            } else if (this.V1 && getVisibility() != 0) {
                setVisibility(0);
                this.V1 = false;
            }
        }
    }

    public final void R0(boolean z) {
        kf9 kf9Var;
        int paddingTop;
        eh9 V;
        kf9 kf9Var2;
        View view;
        boolean z2;
        int i;
        eh9 V2;
        int b;
        int S;
        boolean z3;
        int i2;
        int i3;
        if (((this.J1 || z) && this.e1 != null) || (this.x1 != 0 && this.f1 != null)) {
            pg9 layoutManager = getLayoutManager();
            if (layoutManager instanceof nb6) {
                nb6 nb6Var = (nb6) layoutManager;
                if (nb6Var.o) {
                    if (this.f1 != null) {
                        if (this.x1 == 1) {
                            paddingTop = 0;
                        } else {
                            paddingTop = getPaddingTop();
                        }
                        int i4 = this.x1;
                        float f = 32.0f;
                        int i5 = Integer.MAX_VALUE;
                        if (i4 != 1 && i4 != 3) {
                            if (i4 == 2) {
                                this.m1 = 0.0f;
                                if (this.f1.b() != 0) {
                                    int childCount = getChildCount();
                                    int i6 = 0;
                                    int i7 = Integer.MAX_VALUE;
                                    View view2 = null;
                                    View view3 = null;
                                    for (int i8 = 0; i8 < childCount; i8++) {
                                        View childAt = getChildAt(i8);
                                        int bottom = childAt.getBottom();
                                        if (bottom > this.v1 + paddingTop) {
                                            if (bottom < i5) {
                                                view3 = childAt;
                                                i5 = bottom;
                                            }
                                            i6 = Math.max(i6, bottom);
                                            if (bottom >= bm.M(32.0f) + this.v1 + paddingTop && bottom < i7) {
                                                view2 = childAt;
                                                i7 = bottom;
                                            }
                                        }
                                    }
                                    if (view3 != null && (V2 = V(view3)) != null && (S = this.f1.S((b = V2.b()))) >= 0) {
                                        if (this.r1 != S || this.q1 == null) {
                                            View view4 = this.q1;
                                            if (view4 == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            View T = this.f1.T(S, view4);
                                            if (z3) {
                                                Z0(T, false);
                                            }
                                            this.q1 = T;
                                            T.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0));
                                            View view5 = this.q1;
                                            view5.layout(0, 0, view5.getMeasuredWidth(), this.q1.getMeasuredHeight());
                                            this.r1 = S;
                                        }
                                        if (this.q1 != null && view2 != null && view2.getClass() != this.q1.getClass()) {
                                            this.m1 = 1.0f;
                                        }
                                        int M = this.f1.M(S);
                                        int Q = this.f1.Q(b);
                                        if (i6 != 0 && i6 < getMeasuredHeight() - getPaddingBottom()) {
                                            i2 = -paddingTop;
                                        } else {
                                            i2 = this.v1;
                                        }
                                        int i9 = M - 1;
                                        View view6 = this.q1;
                                        if (Q == i9) {
                                            int height = view6.getHeight();
                                            int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.v1);
                                            if (height2 < height) {
                                                i3 = height2 - height;
                                            } else {
                                                i3 = paddingTop;
                                            }
                                            View view7 = this.q1;
                                            int i10 = paddingTop + i2;
                                            if (i3 < 0) {
                                                view7.setTag(Integer.valueOf(i10 + i3));
                                            } else {
                                                view7.setTag(Integer.valueOf(i10));
                                            }
                                        } else {
                                            view6.setTag(Integer.valueOf(paddingTop + i2));
                                        }
                                        invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int childCount2 = getChildCount();
                        int i11 = 0;
                        int i12 = Integer.MAX_VALUE;
                        View view8 = null;
                        while (i11 < childCount2) {
                            View childAt2 = getChildAt(i11);
                            int bottom2 = childAt2.getBottom();
                            float f2 = f;
                            int i13 = this.v1;
                            if (bottom2 > i13 + paddingTop) {
                                if (bottom2 < i5) {
                                    view8 = childAt2;
                                    i5 = bottom2;
                                }
                                if (bottom2 >= bm.M(f2) + i13 + paddingTop && bottom2 < i12) {
                                    i12 = bottom2;
                                }
                            }
                            i11++;
                            f = f2;
                        }
                        if (view8 != null && (V = V(view8)) != null) {
                            int b2 = V.b();
                            int abs = Math.abs(nb6Var.M0() - b2) + 1;
                            if ((this.J1 || z) && (kf9Var2 = this.e1) != null && !kf9Var2.n && (getAdapter() instanceof lf9)) {
                                this.e1.setProgress(Math.min(1.0f, b2 / ((this.f1.b() - abs) + 1)));
                            }
                            this.p1.addAll(this.o1);
                            this.o1.clear();
                            if (this.f1.b() != 0) {
                                if (this.r1 != b2 || this.s1 != abs) {
                                    this.r1 = b2;
                                    this.s1 = abs;
                                    this.u1 = 1;
                                    int S2 = this.f1.S(b2);
                                    this.t1 = S2;
                                    int M2 = (this.f1.M(S2) + b2) - this.f1.Q(b2);
                                    while (M2 < b2 + abs) {
                                        M2 += this.f1.M(this.t1 + this.u1);
                                        this.u1++;
                                    }
                                }
                                if (this.x1 != 3) {
                                    int i14 = b2;
                                    for (int i15 = this.t1; i15 < this.t1 + this.u1; i15++) {
                                        if (!this.p1.isEmpty()) {
                                            view = (View) this.p1.get(0);
                                            this.p1.remove(0);
                                        } else {
                                            view = null;
                                        }
                                        if (view == null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        View T2 = this.f1.T(i15, view);
                                        if (z2) {
                                            Z0(T2, false);
                                        }
                                        this.o1.add(T2);
                                        int M3 = this.f1.M(i15);
                                        if (i15 == this.t1) {
                                            int Q2 = this.f1.Q(i14);
                                            if (Q2 == M3 - 1) {
                                                T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                            } else if (Q2 == M3 - 2) {
                                                View childAt3 = getChildAt(i14 - b2);
                                                if (childAt3 != null) {
                                                    i = childAt3.getTop() + paddingTop;
                                                } else {
                                                    i = -bm.M(100.0f);
                                                }
                                                T2.setTag(Integer.valueOf(Math.min(i, 0)));
                                            } else {
                                                T2.setTag(0);
                                            }
                                            i14 = (M3 - this.f1.Q(b2)) + i14;
                                        } else {
                                            View childAt4 = getChildAt(i14 - b2);
                                            if (childAt4 != null) {
                                                T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                            } else {
                                                T2.setTag(Integer.valueOf(-bm.M(100.0f)));
                                            }
                                            i14 += M3;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int K0 = nb6Var.K0();
                    nb6Var.M0();
                    if (K0 != -1) {
                        if ((this.J1 || z) && (kf9Var = this.e1) != null && !kf9Var.n) {
                            ig9 adapter = getAdapter();
                            if (adapter instanceof lf9) {
                                lf9 lf9Var = (lf9) adapter;
                                float H = lf9Var.H(this);
                                this.e1.setIsVisible(lf9Var.E(this));
                                this.e1.setProgress(Math.min(1.0f, H));
                                this.e1.b(false);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void S0(float f, float f2) {
        boolean z;
        va7 va7Var;
        int size;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.l2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            c64 c64Var = this.g2;
            int[] iArr2 = this.l2;
            gw1 gw1Var = (gw1) c64Var.d;
            iArr2[0] = (int) gw1Var.R9;
            iArr2[1] = gw1Var.db;
            View childAt = getChildAt(i);
            RectF rectF = bm.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int U = RecyclerView.U(childAt);
                int i2 = this.f2;
                if (i2 != U) {
                    int i3 = this.e2;
                    if (i2 <= i3 && U <= i3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    gw1 gw1Var2 = (gw1) this.g2.d;
                    pu1 pu1Var = gw1Var2.D0;
                    ArrayList arrayList = gw1Var2.M6;
                    int i4 = U - pu1Var.K;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        ab7 ab7Var = (ab7) arrayList.get(i4);
                        if (ab7Var.U == bc2.a && ab7Var.B2() && (va7Var = (va7) gw1Var2.P6.f(ab7Var.d1())) != null) {
                            ArrayList arrayList2 = va7Var.d;
                            if (z) {
                                size = 0;
                            } else {
                                size = arrayList2.size() - 1;
                            }
                            U = arrayList.indexOf((ab7) arrayList2.get(size)) + gw1Var2.D0.K;
                        }
                    }
                    int i5 = this.f2;
                    if (z) {
                        if (U > i5) {
                            if (!this.g2.a) {
                                for (int i6 = i5 + 1; i6 <= U; i6++) {
                                    if (i6 != this.e2 && this.g2.b(i6)) {
                                        this.g2.j(min2, min, i6, true);
                                    }
                                }
                            }
                        } else {
                            while (i5 > U) {
                                if (i5 != this.e2 && this.g2.b(i5)) {
                                    this.g2.j(min2, min, i5, false);
                                }
                                i5--;
                            }
                        }
                    } else if (U > i5) {
                        while (i5 < U) {
                            if (i5 != this.e2 && this.g2.b(i5)) {
                                this.g2.j(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.g2.a) {
                        for (int i7 = i5 - 1; i7 >= U; i7--) {
                            if (i7 != this.e2 && this.g2.b(i7)) {
                                this.g2.j(min2, min, i7, true);
                            }
                        }
                    }
                }
                if (!this.g2.a) {
                    this.f2 = U;
                    return;
                }
                return;
            }
        }
    }

    public final void T0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if ((this.H2 != null || (this.S2 != null && this.X2)) && view != null && B1(view) && o1(view)) {
            int T = RecyclerView.T(view);
            boolean z3 = false;
            if (T == -1) {
                z2 = false;
                z = false;
            } else {
                View a1 = a1(T - 1);
                View a12 = a1(T + 1);
                if (a1 != null && o1(a1)) {
                    z = true;
                } else {
                    z = false;
                }
                if (a12 != null && o1(a12)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            RectF rectF = bm.P;
            rectF.set(view.getX(), Math.max((-this.M2) - this.R2, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.M2, M0(view)));
            if (z && z2) {
                if (C1(view) >= rectF.top) {
                    z = true;
                } else {
                    z = false;
                }
                if (M0(view) <= rectF.bottom) {
                    z3 = true;
                }
                if (!z || !z3) {
                    z2 = z3;
                } else {
                    return;
                }
            }
            if (!z) {
                Path path = this.Z2;
                if (!z2) {
                    path.rewind();
                    Path path2 = this.Z2;
                    float f = this.M2;
                    path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                    canvas.clipPath(this.Z2);
                    return;
                }
                path.rewind();
                this.Z2.addRoundRect(rectF, this.N2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            } else if (!z2) {
                this.Z2.rewind();
                this.Z2.addRoundRect(rectF, this.O2, Path.Direction.CW);
                canvas.clipPath(this.Z2);
            }
        }
    }

    public final void V0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        float f;
        float f2;
        if (view != null && view2 != null) {
            float f4 = 0.0f;
            if (view2 instanceof z26) {
                f = ((z26) view2).getBottomInfoMargin();
            } else {
                f = 0.0f;
            }
            RectF rectF = bm.P;
            float left = view.getLeft();
            float f5 = (-this.M2) - this.R2;
            float C1 = C1(view);
            if (z) {
                f2 = this.M2;
            } else {
                f2 = 0.0f;
            }
            float max = Math.max(f5, C1 - f2);
            float right = view.getRight();
            float height = getHeight() + this.M2;
            float M0 = M0(view2);
            if (z2) {
                f4 = this.M2;
            }
            rectF.set(left, max, right, Math.min(height, (M0 + f4) - f));
            if (rectF.bottom >= rectF.top) {
                float f6 = this.M2;
                this.K2.j(canvas, rectF, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(view.getAlpha()));
            }
        }
    }

    public final void W0(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg9.W0(android.graphics.Canvas):void");
    }

    public final void X0(Canvas canvas) {
        wv9 wv9Var;
        fw2 fw2Var;
        View view;
        Rect rect = this.F1;
        if (!rect.isEmpty() && (wv9Var = this.C1) != null) {
            int i = this.H1;
            if ((i == -2 || i == this.D1) && this.E1 != null) {
                if (getAdapter() instanceof cg9) {
                    ((cg9) getAdapter()).getClass();
                }
                this.C1.setBounds(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
            } else {
                wv9Var.setBounds(rect);
            }
            canvas.save();
            int i2 = this.H1;
            if ((i2 == -2 || i2 == this.D1) && (fw2Var = this.n2) != null) {
                fw2Var.accept(canvas);
            }
            int i3 = this.H1;
            if ((i3 == -2 || i3 == this.D1) && (view = this.E1) != null) {
                canvas.translate(view.getX() - rect.left, this.E1.getY() - rect.top);
                this.C1.setAlpha((int) (this.E1.getAlpha() * 255.0f));
            }
            if (this.H2 == null && (this.S2 == null || !this.X2)) {
                this.C1.draw(canvas);
            } else {
                canvas.save();
                T0(canvas, this.E1);
                this.C1.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public boolean Y0() {
        if (getAdapter() != null && !this.W1 && getAdapter().b() == 0) {
            return true;
        }
        return false;
    }

    public final void Z0(View view, boolean z) {
        if (view != null) {
            if (!view.isLayoutRequested() && !z) {
                return;
            }
            int i = this.x1;
            if (i == 1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            } else if (i == 2) {
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0);
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
            }
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public void a(sob sobVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            sobVar.b = true;
        } else if (e1() && getOverScrollMode() != 2) {
            sobVar.b = true;
        } else {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                og9 a0 = a0(i);
                if ((a0 instanceof hp5) && ((a0 != this.H2 && a0 != this.S2) || this.G2)) {
                    ((hp5) a0).a(sobVar, rectF);
                }
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    sobVar.getClass();
                    iw1.a(sobVar, childAt);
                }
            }
        }
    }

    public final View a1(int i) {
        if (i != -1) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                int T = RecyclerView.T(childAt);
                if (T != -1 && T == i) {
                    return childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final Drawable b1(View view, boolean z) {
        boolean z2;
        boolean z3;
        float f;
        if (view.getParent() == this && g1() && o1(view)) {
            int T = RecyclerView.T(view);
            boolean z4 = true;
            if (T == -1) {
                z3 = false;
                z2 = false;
            } else {
                View a1 = a1(T - 1);
                View a12 = a1(T + 1);
                if (a1 != null && o1(a1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (a12 != null && o1(a12)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            RectF rectF = new RectF();
            float f2 = 0.0f;
            rectF.set(view.getX(), Math.max(0.0f, C1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), M0(view)));
            if (z2 && z3 && !z) {
                if (C1(view) >= rectF.top) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (M0(view) > rectF.bottom) {
                    z4 = false;
                }
                if (z2 && z4 && !this.X2) {
                    return cyb.Y(0, cyb.u0(cyb.X5, this.o2));
                }
                z3 = z4;
            }
            if (this.X2) {
                if (z2 && !z) {
                    f = 0.0f;
                } else {
                    f = this.M2;
                }
                if (!z3 || z) {
                    f2 = this.M2;
                }
                return new if9(view, this.K2, rectF, f, f2);
            }
            Path path = new Path();
            if ((!z2 && !z3) || z) {
                path.rewind();
                float f4 = this.M2;
                path.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            } else if (!z2) {
                path.rewind();
                path.addRoundRect(rectF, this.N2, Path.Direction.CW);
            } else if (!z3) {
                path.rewind();
                path.addRoundRect(rectF, this.O2, Path.Direction.CW);
            }
            return new jf9(this, view, path, rectF);
        }
        return null;
    }

    public Integer c1(int i) {
        dz4 dz4Var = this.w2;
        if (dz4Var != null) {
            return (Integer) dz4Var.n(Integer.valueOf(i));
        }
        return null;
    }

    @Override
    public final boolean canScrollVertically(int i) {
        if (this.S1 && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    public final boolean d1(int i, View view) {
        int T;
        if (view != null && i <= 0 && getAdapter() != null && this.J2 != null && (T = RecyclerView.T(view)) != -1 && T != 0) {
            return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(T - 1)))).booleanValue();
        }
        return false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        View view;
        float f;
        hf9 hf9Var = this.m2;
        if (hf9Var != null) {
            dg9 dg9Var = hf9Var.a;
            if (hf9Var.d || hf9Var.e) {
                for (int i = 0; i < dg9Var.getChildCount(); i++) {
                    View childAt = dg9Var.getChildAt(i);
                    int T = RecyclerView.T(childAt);
                    if (T >= 0 && !hf9Var.c.contains(childAt)) {
                        Float f2 = (Float) hf9Var.b.get(T, null);
                        if (f2 == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f2.floatValue());
                        }
                    }
                }
                hf9Var.d = false;
            }
        }
        if (this.T0 && this.A1) {
            X0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.T0 && !this.A1) {
            X0(canvas);
        }
        s86 s86Var = this.c1;
        if (s86Var != null) {
            s86Var.draw(canvas);
        }
        if (!this.y1) {
            int i2 = this.x1;
            float f4 = 0.0f;
            if (i2 == 1) {
                if (this.f1 != null && !this.o1.isEmpty()) {
                    for (int i3 = 0; i3 < this.o1.size(); i3++) {
                        View view2 = (View) this.o1.get(i3);
                        int save = canvas.save();
                        int intValue = ((Integer) view2.getTag()).intValue();
                        if (hi6.a0) {
                            f = getWidth() - view2.getWidth();
                        } else {
                            f = 0.0f;
                        }
                        canvas.translate(f, intValue);
                        canvas.clipRect(0, 0, getWidth(), view2.getMeasuredHeight());
                        view2.draw(canvas);
                        canvas.restoreToCount(save);
                    }
                }
            } else if (i2 == 2 && this.f1 != null && (view = this.q1) != null && view.getAlpha() != 0.0f) {
                int save2 = canvas.save();
                int intValue2 = ((Integer) this.q1.getTag()).intValue();
                if (hi6.a0) {
                    f4 = getWidth() - this.q1.getWidth();
                }
                canvas.translate(f4, intValue2);
                Drawable drawable = this.k1;
                if (drawable != null) {
                    drawable.setBounds(0, this.q1.getMeasuredHeight(), getWidth(), this.k1.getIntrinsicHeight() + this.q1.getMeasuredHeight());
                    this.k1.setAlpha((int) (this.l1 * 255.0f));
                    this.k1.draw(canvas);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long min = Math.min(20L, elapsedRealtime - this.n1);
                    this.n1 = elapsedRealtime;
                    float f5 = this.l1;
                    float f6 = this.m1;
                    if (f5 < f6) {
                        float f7 = (((float) min) / 180.0f) + f5;
                        this.l1 = f7;
                        if (f7 > f6) {
                            this.l1 = f6;
                        }
                        invalidate();
                    } else if (f5 > f6) {
                        float f8 = f5 - (((float) min) / 180.0f);
                        this.l1 = f8;
                        if (f8 < f6) {
                            this.l1 = f6;
                        }
                        invalidate();
                    }
                }
                canvas.clipRect(0, 0, getWidth(), this.q1.getMeasuredHeight());
                this.q1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.y2 == 0 && this.z2) {
                setOverScrollMode(0);
            }
            this.y2++;
        } else if (action == 1 || action == 3) {
            int i = this.y2 - 1;
            this.y2 = i;
            if (i == 0 && this.z2) {
                setOverScrollMode(2);
            }
        }
        kf9 fastScroll = getFastScroll();
        if ((fastScroll != null && fastScroll.b0 && fastScroll.m0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || (this.f1 != null && (view = this.q1) != null && view.getAlpha() != 0.0f && this.q1.dispatchTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if ((this.H2 != null || (this.S2 != null && this.X2)) && !this.B2) {
            canvas.save();
            T0(canvas, view);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        F1();
    }

    public void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (e1() && getOverScrollMode() != 2) {
            if (this.F2 == null) {
                this.F2 = new Matrix();
            }
            int save = canvas.save();
            Matrix matrix = getMatrix();
            if (!matrix.isIdentity() && matrix.invert(this.F2)) {
                canvas.concat(this.F2);
            }
            canvas.translate(-getLeft(), -getTop());
            try {
                super.drawChild(canvas, this, uptimeMillis);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        P0(canvas, rectF, uptimeMillis);
    }

    public final boolean e1() {
        hw3[] hw3VarArr;
        for (hw3 hw3Var : this.E2.a) {
            if (hw3Var != null && hw3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f1(int i, View view) {
        int T;
        if (view != null && i >= getChildCount() - 1 && getAdapter() != null && this.J2 != null && (T = RecyclerView.T(view)) != -1 && T != getAdapter().b() - 1) {
            return ((Boolean) this.J2.a(Integer.valueOf(getAdapter().d(T + 1)))).booleanValue();
        }
        return false;
    }

    public final boolean g1() {
        if (this.H2 == null && this.S2 == null) {
            return false;
        }
        return true;
    }

    public View getEmptyView() {
        return this.b1;
    }

    public kf9 getFastScroll() {
        return this.e1;
    }

    public ArrayList<View> getHeaders() {
        return this.o1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.p1;
    }

    public rf9 getOnItemClickListener() {
        return this.U0;
    }

    public ug9 getOnScrollListener() {
        return this.Z0;
    }

    public View getPinnedHeader() {
        return this.q1;
    }

    public View getPressedChildView() {
        return this.M1;
    }

    public int getSectionColorForDecoration() {
        return cyb.u0(cyb.X5, this.o2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return hp2.o(cyb.u0(this.W2, this.o2), 255);
    }

    public boolean getSectionsDrawBackground() {
        return this.U2;
    }

    public int getSectionsOverscanTop() {
        return this.R2;
    }

    public Drawable getSelectorDrawable() {
        return this.C1;
    }

    public int getSelectorDrawableColor() {
        return this.v2;
    }

    public Rect getSelectorRect() {
        return this.F1;
    }

    public ViewParent getTouchParent() {
        return null;
    }

    public final void h1() {
        if (!this.h1) {
            this.h1 = true;
            if (getVisibility() != 8) {
                setVisibility(8);
            }
            View view = this.b1;
            if (view != null && view.getVisibility() != 8) {
                this.b1.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i1(boolean z) {
        View view = this.M1;
        if (view != null) {
            r1(view, 0.0f, 0.0f, false);
            this.M1 = null;
            if (z) {
                u1(view, null);
            }
        }
        if (!z) {
            this.C1.setState(StateSet.NOTHING);
            this.F1.setEmpty();
        }
    }

    @Override
    public void j0(View view) {
        if (getAdapter() instanceof cg9) {
            eh9 I = I(view);
            if (I != null) {
                view.setEnabled(((cg9) getAdapter()).D(I));
                if (this.p2) {
                    view.setAccessibilityDelegate(this.q2);
                    return;
                }
                return;
            }
            return;
        }
        view.setEnabled(false);
        view.setAccessibilityDelegate(null);
    }

    public final void j1(of9 of9Var) {
        k1(of9Var, 700, true);
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wv9 wv9Var = this.C1;
        if (wv9Var != null) {
            wv9Var.jumpToCurrentState();
        }
    }

    public final void k1(of9 of9Var, int i, boolean z) {
        i49 i49Var = this.U1;
        if (i49Var != null) {
            bm.r(i49Var);
            this.U1 = null;
        }
        eh9 M = M(of9Var.run());
        if (M != null) {
            View view = M.a;
            int c = M.c();
            this.x2 = c;
            s1(c, view);
            wv9 wv9Var = this.C1;
            if (wv9Var != null) {
                Drawable current = wv9Var.getCurrent();
                if (current instanceof TransitionDrawable) {
                    if (this.W0 == null && this.V0 == null) {
                        ((TransitionDrawable) current).resetTransition();
                    } else {
                        ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                    }
                }
                this.C1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
            }
            wv9 wv9Var2 = this.C1;
            if (wv9Var2 != null && wv9Var2.isStateful() && this.C1.setState(getDrawableStateForSelector())) {
                invalidateDrawable(this.C1);
            }
            if (i > 0) {
                this.T1 = null;
                i49 i49Var2 = new i49(this, (byte) 15);
                this.U1 = i49Var2;
                bm.g3(i49Var2, i);
            }
        } else if (z) {
            this.T1 = of9Var;
        }
    }

    public final void l1() {
        ymc ymcVar;
        vmc vmcVar;
        og9 og9Var = this.H2;
        if (og9Var != null) {
            u0(og9Var);
            this.H2 = null;
        }
        og9 og9Var2 = this.S2;
        if (og9Var2 != null) {
            u0(og9Var2);
            this.S2 = null;
        }
        ymc ymcVar2 = this.I2;
        if (ymcVar2 != null && (ymcVar = this.J2) != null && (vmcVar = this.K2) != null) {
            boolean z = this.T2;
            int i = this.P2;
            if (!z) {
                jl0 jl0Var = new jl0(this, ymcVar2, ymcVar, i, this.M2, vmcVar, this.Q2, this.U2, this.V2, this.X2);
                this.S2 = jl0Var;
                i(jl0Var);
                return;
            }
            pf9 pf9Var = new pf9(this, ymcVar2, i, this.Q2);
            this.H2 = pf9Var;
            i(pf9Var);
        }
    }

    public void m1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof vxb) {
                ((vxb) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean n1(int i) {
        if (this.L2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.L2.size(); i2++) {
                long longValue = ((Long) this.L2.get(i2)).longValue();
                Typeface typeface = bm.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o1(View view) {
        jl0 jl0Var = this.S2;
        if (jl0Var != null) {
            return jl0Var.t(view);
        }
        pf9 pf9Var = this.H2;
        if (pf9Var != null && ((Boolean) pf9Var.a.a(view)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        kf9 kf9Var = this.e1;
        if (kf9Var != null && kf9Var.getParent() != getParent()) {
            ViewGroup viewGroup = (ViewGroup) this.e1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.e1);
            }
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        hf9 hf9Var = this.m2;
        if (hf9Var != null) {
            hf9Var.a();
        }
        if (this.u2) {
            this.u2 = false;
            rv7.e().k(rv7.m1, 512);
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (this.P1) {
                v1(this, true);
            }
            if (this.a1 != null || super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p1(i2);
        R0(false);
        of9 of9Var = this.T1;
        if (of9Var != null) {
            k1(of9Var, 700, false);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        q1();
        this.b2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        s86 s86Var = this.c1;
        if (s86Var != null) {
            s86Var.requestLayout();
        }
        int i5 = this.x1;
        if (i5 == 1) {
            if (this.f1 != null && !this.o1.isEmpty()) {
                for (int i6 = 0; i6 < this.o1.size(); i6++) {
                    Z0((View) this.o1.get(i6), true);
                }
            }
        } else if (i5 == 2 && this.f1 != null && (view = this.q1) != null) {
            Z0(view, true);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        kf9 kf9Var = this.e1;
        if (kf9Var != null && kf9Var.n) {
            return false;
        }
        boolean z = this.c2;
        gd7 gd7Var = this.D2;
        if (z && motionEvent.getAction() != 0 && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (this.j2 == Float.MAX_VALUE && this.k2 == Float.MAX_VALUE) {
                this.j2 = motionEvent.getX();
                this.k2 = motionEvent.getY();
            }
            if (!this.d2 && Math.abs(motionEvent.getY() - this.k2) > this.b2) {
                this.d2 = true;
                v1(this, true);
            }
            if (this.d2) {
                S0(motionEvent.getX(), motionEvent.getY());
                c64 c64Var = this.g2;
                int[] iArr = this.l2;
                gw1 gw1Var = (gw1) c64Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.db;
                if (motionEvent.getY() > (getMeasuredHeight() - bm.M(56.0f)) - this.l2[1] && (this.f2 >= this.e2 || !this.g2.a)) {
                    this.i2 = false;
                    if (!this.h2) {
                        this.h2 = true;
                        bm.r(gd7Var);
                        bm.f3(gd7Var);
                        return true;
                    }
                } else if (motionEvent.getY() < bm.M(56.0f) + this.l2[0] && (this.f2 <= this.e2 || !this.g2.a)) {
                    this.i2 = true;
                    if (!this.h2) {
                        this.h2 = true;
                        bm.r(gd7Var);
                        bm.f3(gd7Var);
                        return true;
                    }
                } else {
                    this.h2 = false;
                    bm.r(gd7Var);
                }
            }
            return true;
        }
        this.j2 = Float.MAX_VALUE;
        this.k2 = Float.MAX_VALUE;
        this.c2 = false;
        this.d2 = false;
        v1(this, false);
        this.h2 = false;
        bm.r(gd7Var);
        return super.onTouchEvent(motionEvent);
    }

    public final void p1(int i) {
        int i2;
        kf9 kf9Var = this.e1;
        if (kf9Var != null) {
            this.I1 = true;
            if (kf9Var.a) {
                i2 = getPaddingTop();
            } else {
                i2 = kf9Var.i0;
            }
            int i3 = i + i2;
            kf9 kf9Var2 = this.e1;
            if (kf9Var2.h0) {
                kf9Var2.layout(0, i3, kf9Var2.getMeasuredWidth(), this.e1.getMeasuredHeight() + i3);
            } else {
                int measuredWidth = getMeasuredWidth() - this.e1.getMeasuredWidth();
                kf9 kf9Var3 = this.e1;
                kf9Var3.layout(measuredWidth, i3, kf9Var3.getMeasuredWidth() + measuredWidth, this.e1.getMeasuredHeight() + i3);
            }
            this.I1 = false;
        }
    }

    public final void q1() {
        int i;
        kf9 kf9Var = this.e1;
        if (kf9Var != null && kf9Var.getLayoutParams() != null) {
            kf9 kf9Var2 = this.e1;
            if (kf9Var2.a) {
                i = getPaddingTop();
            } else {
                i = kf9Var2.i0;
            }
            int measuredHeight = (getMeasuredHeight() - i) - getPaddingBottom();
            this.e1.getLayoutParams().height = measuredHeight;
            this.e1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(132.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void r1(View view, float f, float f2, boolean z) {
        if (!this.i1 && view != null) {
            view.setPressed(z);
        }
    }

    @Override
    public void requestLayout() {
        if (!this.W1 && !this.C2) {
            super.requestLayout();
        }
    }

    public final void s1(int i, View view) {
        boolean z;
        int i2;
        int i3;
        i49 i49Var = this.U1;
        if (i49Var != null) {
            bm.r(i49Var);
            this.U1 = null;
            this.T1 = null;
        }
        if (this.C1 != null) {
            if (i != this.D1) {
                z = true;
            } else {
                z = false;
            }
            if (getAdapter() instanceof cg9) {
                ((cg9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.D1 = i;
            }
            this.E1 = view;
            if (this.B1 == 8) {
                cyb.E1(this.C1, this.Z1, 0);
            } else if (this.a2 > 0 && getAdapter() != null) {
                wv9 wv9Var = this.C1;
                if (i == 0) {
                    i2 = this.a2;
                } else {
                    i2 = 0;
                }
                if (i == getAdapter().b() - 2) {
                    i3 = this.a2;
                } else {
                    i3 = 0;
                }
                cyb.E1(wv9Var, i2, i3);
            }
            int left = view.getLeft();
            int top = view.getTop();
            int right = view.getRight();
            int bottom = view.getBottom();
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            boolean isEnabled = view.isEnabled();
            if (this.G1 != isEnabled) {
                this.G1 = isEnabled;
            }
            if (z) {
                this.C1.setVisible(false, false);
                this.C1.setState(StateSet.NOTHING);
            }
            setListSelectorColor(c1(i));
            this.C1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.C1.setVisible(true, false);
            }
        }
    }

    public void setAccessibilityEnabled(boolean z) {
        this.p2 = z;
    }

    @Override
    public void setAdapter(ig9 ig9Var) {
        ig9 adapter = getAdapter();
        ec5 ec5Var = this.s2;
        if (adapter != null) {
            adapter.a.unregisterObserver(ec5Var);
        }
        ArrayList arrayList = this.o1;
        if (arrayList != null) {
            arrayList.clear();
            this.p1.clear();
        }
        this.r1 = -1;
        this.D1 = -1;
        this.E1 = null;
        this.F1.setEmpty();
        this.q1 = null;
        if (ig9Var instanceof yf9) {
            this.f1 = (yf9) ig9Var;
        } else {
            this.f1 = null;
        }
        super.setAdapter(ig9Var);
        if (ig9Var != null) {
            ig9Var.B(ec5Var);
        }
        Q0(false);
    }

    public void setAllowItemsInteractionDuringAnimation(boolean z) {
        this.j1 = z;
    }

    public void setAllowStopHeaveOperations(boolean z) {
        this.w1 = z;
    }

    public void setBitmapSectionsBackgroundColorKey(int i) {
        if (this.W2 == i) {
            return;
        }
        this.W2 = i;
        invalidate();
    }

    public void setCaptureSectionsDecoratorAllowed(boolean z) {
        this.G2 = z;
        if (z) {
            setLegacySections(false);
        }
    }

    public void setDisableHighlightState(boolean z) {
        this.i1 = z;
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.P1 = z;
    }

    public void setDrawSelection(boolean z) {
        this.T0 = z;
    }

    public void setDrawSelectorBehind(boolean z) {
        this.A1 = z;
    }

    public void setEmptyView(View view) {
        View view2 = this.b1;
        if (view2 != view) {
            if (view2 != null) {
                view2.animate().setListener(null).cancel();
            }
            this.b1 = view;
            if (this.X1 && view != null) {
                view.setVisibility(8);
            }
            if (this.h1) {
                View view3 = this.b1;
                if (view3 != null) {
                    this.A2 = 8;
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            this.A2 = -1;
            Q0(false);
        }
    }

    public void setFastScrollEnabled(int i) {
        this.e1 = new kf9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.e1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        int i;
        kf9 kf9Var = this.e1;
        if (kf9Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        kf9Var.setVisibility(i);
        this.e1.b0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.z1 = z;
    }

    public void setInstantClick(boolean z) {
        this.Q1 = z;
    }

    @Override
    public void setItemAnimator(ng9 ng9Var) {
        super.setItemAnimator(ng9Var);
    }

    public void setItemSelectorColorProvider(dz4 dz4Var) {
        this.w2 = dz4Var;
    }

    public void setItemsEnterAnimator(hf9 hf9Var) {
        this.m2 = hf9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.T2 == z) {
            return;
        }
        this.T2 = z;
        l1();
        d0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        int i;
        if (num == null) {
            if (g1()) {
                i = cyb.d6;
            } else {
                i = cyb.c6;
            }
            intValue = cyb.u0(i, this.o2);
        } else {
            intValue = num.intValue();
        }
        this.v2 = intValue;
        cyb.F1(this.C1, intValue, true);
    }

    public void setOnInterceptTouchListener(qf9 qf9Var) {
        this.a1 = qf9Var;
    }

    public void setOnItemClickListener(rf9 rf9Var) {
        this.U0 = rf9Var;
    }

    public void setOnItemLongClickListener(tf9 tf9Var) {
        boolean z;
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.W0 = tf9Var;
        xl4 xl4Var = this.L1;
        if (tf9Var != null) {
            z = true;
        } else {
            z = false;
        }
        iz4 iz4Var = (iz4) xl4Var.b;
        iz4Var.t = z;
        iz4Var.u = longPressTimeout;
    }

    @Override
    public void setOnScrollListener(ug9 ug9Var) {
        this.Z0 = ug9Var;
    }

    public void setPinnedHeaderShadowDrawable(Drawable drawable) {
        this.k1 = drawable;
    }

    public void setPinnedSectionOffsetY(int i) {
        this.v1 = i;
        invalidate();
    }

    public void setResetSelectorOnChanged(boolean z) {
        this.r2 = z;
    }

    public void setScrollEnabled(boolean z) {
        this.S1 = z;
    }

    public void setSections(boolean z) {
        z1(bm.M(12.0f), bm.M(16.0f), z);
    }

    public void setSectionsBackgroundDrawer(vmc vmcVar) {
        boolean z;
        if (this.I2 == null) {
            return;
        }
        if (vmcVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.X2 = z;
        if (vmcVar == null) {
            vmcVar = new x78(this, (byte) 27);
        }
        this.K2 = vmcVar;
        l1();
        d0();
        invalidate();
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.U2 != z) {
            this.U2 = z;
            if (z) {
                setLegacySections(false);
            }
            jl0 jl0Var = this.S2;
            if (jl0Var != null) {
                dg9 dg9Var = jl0Var.a;
                if (jl0Var.L != z) {
                    jl0Var.L = z;
                    dg9Var.d0();
                    dg9Var.invalidate();
                }
                this.z1 = false;
                if (this.b1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(bg9 bg9Var) {
        if (this.V2 != bg9Var) {
            this.V2 = bg9Var;
            jl0 jl0Var = this.S2;
            if (jl0Var != null) {
                dg9 dg9Var = jl0Var.a;
                if (jl0Var.M != bg9Var) {
                    jl0Var.M = bg9Var;
                    dg9Var.d0();
                    dg9Var.invalidate();
                }
            }
        }
    }

    public void setSectionsOverscanTop(int i) {
        this.R2 = i;
    }

    public void setSectionsType(int i) {
        this.x1 = i;
        if (i != 1 && i != 3) {
            return;
        }
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
    }

    public void setSelectorDrawableColor(int i) {
        this.v2 = i;
        wv9 wv9Var = this.C1;
        wv9 wv9Var2 = null;
        if (wv9Var != null) {
            wv9Var.setCallback(null);
        }
        int i2 = this.B1;
        if (i2 == 8) {
            wv9Var2 = cyb.V(i, this.Z1, 0);
            this.C1 = wv9Var2;
        } else if (i2 == 9) {
            this.C1 = null;
        } else {
            int i3 = this.a2;
            if (i3 > 0) {
                wv9Var2 = cyb.V(i, i3, i3);
                this.C1 = wv9Var2;
            } else {
                int i4 = this.Z1;
                if (i4 > 0 && i2 != 1) {
                    wv9Var2 = cyb.g0(i4, i4, i4, i4, 0, i, -16777216);
                    this.C1 = wv9Var2;
                } else if (i2 == 2) {
                    wv9Var2 = cyb.c0(i, 2, -1);
                    this.C1 = wv9Var2;
                } else {
                    wv9Var2 = cyb.c0(i, i2, i4);
                    this.C1 = wv9Var2;
                }
            }
        }
        if (wv9Var2 != null) {
            wv9Var2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.Z1 = i;
    }

    public void setSelectorTransformer(fw2 fw2Var) {
        this.n2 = fw2Var;
    }

    public void setSelectorType(int i) {
        this.B1 = i;
    }

    public void setSkipDrawSection(boolean z) {
        this.y1 = z;
    }

    public void setTopBottomSelectorRadius(int i) {
        this.a2 = i;
    }

    public void setTranslateSelector(boolean z) {
        int i;
        if (z) {
            i = -2;
        } else {
            i = -1;
        }
        this.H1 = i;
    }

    public void setTranslateSelectorPosition(int i) {
        if (i <= 0) {
            i = -1;
        }
        this.H1 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        kf9 kf9Var = this.e1;
        if (kf9Var != null) {
            kf9Var.setTranslationY(f);
        }
    }

    @Override
    public void setVerticalScrollBarEnabled(boolean z) {
        if (a3 != null) {
            super.setVerticalScrollBarEnabled(z);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.V1 = false;
        }
    }

    public final void t1() {
        int i;
        i49 i49Var = this.U1;
        if (i49Var != null) {
            bm.r(i49Var);
            this.U1.run();
            this.U1 = null;
            this.E1 = null;
            return;
        }
        this.U1 = null;
        this.T1 = null;
        View view = this.E1;
        if (view != null && (i = this.x2) != -1) {
            s1(i, view);
            wv9 wv9Var = this.C1;
            if (wv9Var != null) {
                wv9Var.setState(new int[0]);
                invalidateDrawable(this.C1);
            }
            this.E1 = null;
            this.x2 = -1;
            return;
        }
        wv9 wv9Var2 = this.C1;
        if (wv9Var2 != null) {
            Drawable current = wv9Var2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        wv9 wv9Var3 = this.C1;
        if (wv9Var3 != null && wv9Var3.isStateful() && this.C1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.C1);
        }
    }

    public final void u1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.F1;
            if (!rect.isEmpty()) {
                if (view.isEnabled()) {
                    s1(this.N1, view);
                    wv9 wv9Var = this.C1;
                    if (wv9Var != null) {
                        Drawable current = wv9Var.getCurrent();
                        if (current instanceof TransitionDrawable) {
                            ((TransitionDrawable) current).resetTransition();
                        }
                        if (motionEvent != null) {
                            this.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                        }
                    }
                } else {
                    rect.setEmpty();
                }
                F1();
            }
        }
    }

    public final void v1(dg9 dg9Var, boolean z) {
        ViewParent parent;
        if (dg9Var != null && (parent = dg9Var.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(z);
            ViewParent touchParent = getTouchParent();
            if (touchParent == null) {
                return;
            }
            touchParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.C1 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w1(int i, boolean z) {
        this.X1 = z;
        this.Y1 = i;
    }

    @Override
    public final boolean x(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (this.Y0) {
            uf9 uf9Var = this.X0;
            if (uf9Var != null) {
                uf9Var.h(i2);
            }
            iArr[0] = i;
            iArr[1] = i2;
            return true;
        }
        return super.x(i, i2, i3, iArr, iArr2);
    }

    public final void x1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.C2 = true;
        setPadding(i, i2, i3, i4);
        this.C2 = false;
    }

    public final void y1() {
        z1(bm.M(12.0f), bm.M(16.0f), false);
    }

    public void z1(int i, float f, boolean z) {
        vb vbVar = new vb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new r(this, vbVar, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 8));
        A1((ymc) pair.first, (ymc) pair.second, i, f, z);
    }

    public void setOnItemClickListener(sf9 sf9Var) {
        this.V0 = sf9Var;
    }

    public void setOnItemLongClickListener(uf9 uf9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.X0 = uf9Var;
        xl4 xl4Var = this.L1;
        boolean z = uf9Var != null;
        iz4 iz4Var = (iz4) xl4Var.b;
        iz4Var.t = z;
        iz4Var.u = longPressTimeout;
    }

    public dg9(Context context) {
        this(context, null);
    }
}
