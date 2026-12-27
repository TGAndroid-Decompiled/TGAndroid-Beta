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
public class oo9 extends RecyclerView implements av5 {
    public static int[] c3;
    public static boolean d3;
    public static final Method e3;
    public static final Paint f3;
    private static final Path g3;
    public static final float[] h3;
    public int A1;
    public int A2;
    public boolean B1;
    public int B2;
    public boolean C1;
    public boolean C2;
    public boolean D1;
    public int D2;
    public int E1;
    public boolean E2;
    public e4a F1;
    public boolean F2;
    public int G1;
    public final ak7 G2;
    public View H1;
    public final yz3 H2;
    public final Rect I1;
    public Matrix I2;
    public boolean J1;
    public boolean J2;
    public int K1;
    public ao9 K2;
    public boolean L1;
    public rhe L2;
    public boolean M1;
    public rhe M2;
    public boolean N1;
    public ui9 N2;
    public bl3 O1;
    public ArrayList O2;
    public View P1;
    public float P2;
    public int Q1;
    public float[] Q2;
    public boolean R1;
    public float[] R2;
    public boolean S1;
    public int S2;
    public boolean T1;
    public boolean T2;
    public go9 U1;
    public int U2;
    public boolean V1;
    public rm0 V2;
    public boolean W0;
    public zn9 W1;
    public boolean W2;
    public co9 X0;
    public d99 X1;
    public boolean X2;
    public do9 Y0;
    public boolean Y1;
    public mo9 Y2;
    public eo9 Z0;
    public boolean Z1;
    public int Z2;
    public fo9 a1;
    public boolean a2;
    public ArrayList a3;
    public boolean b1;
    public boolean b2;
    private final Path b3;
    public fp9 c1;
    public int c2;
    public bo9 d1;
    public int d2;
    public View e1;
    public int e2;
    public af6 f1;
    public boolean f2;
    public e25 g1;
    public boolean g2;
    public vn9 h1;
    public int h2;
    public jo9 i1;
    public int i2;
    public boolean j1;
    public x94 j2;
    public boolean k1;
    public boolean k2;
    public boolean l1;
    public boolean l2;
    public boolean m1;
    public float m2;
    public Drawable n1;
    public float n2;
    public float o1;
    public int[] o2;
    public float p1;
    public tn9 p2;
    public long q1;
    public gy2 q2;
    public ArrayList r1;
    public final krd r2;
    public ArrayList s1;
    public boolean s2;
    public View t1;
    public final rz1 t2;
    public int u1;
    public boolean u2;
    public int v1;
    public final vh5 v2;
    public int w1;
    public Paint w2;
    public int x1;
    public boolean x2;
    public int y1;
    public int y2;
    public boolean z1;
    public g45 z2;

    static {
        Method method;
        try {
            method = View.class.getDeclaredMethod("initializeScrollbars", TypedArray.class);
        } catch (Exception unused) {
            method = null;
        }
        e3 = method;
        f3 = new Paint(1);
        new Paint(1);
        g3 = new Path();
        h3 = new float[8];
    }

    public oo9(Context context, krd krdVar) {
        super(context);
        this.W0 = true;
        this.m1 = true;
        this.u1 = -1;
        this.v1 = -1;
        this.B1 = false;
        this.C1 = true;
        this.E1 = 2;
        this.I1 = new Rect();
        this.K1 = -1;
        this.V1 = true;
        this.m2 = Float.MAX_VALUE;
        this.n2 = Float.MAX_VALUE;
        this.s2 = true;
        this.t2 = new rz1();
        this.u2 = true;
        this.v2 = new vh5(this, (byte) 2);
        this.G2 = new ak7(this, (byte) 13);
        this.W2 = true;
        this.Y2 = mo9.a;
        this.Z2 = ord.U6;
        this.b3 = new Path();
        this.r2 = krdVar;
        yz3 yz3Var = new yz3();
        this.H2 = yz3Var;
        setEdgeEffectFactory(yz3Var);
        qsd.l(this, 21, ord.m8, krdVar);
        qsd.l(this, 20, ord.c6, krdVar);
        try {
            if (!d3) {
                int[] iArr = null;
                try {
                    Field field = Class.forName("com.android.internal.R$styleable").getField("View");
                    if (field != null) {
                        iArr = (int[]) field.get(null);
                    }
                } catch (Throwable unused) {
                }
                c3 = iArr;
                if (iArr == null) {
                    c3 = new int[0];
                }
                d3 = true;
            }
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(c3);
            Method method = e3;
            if (method != null) {
                method.invoke(this, obtainStyledAttributes);
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
        super.setOnScrollListener(new bk7(this, (byte) 13));
        k(new z66(this, context));
    }

    public static float D1(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getTop();
        }
        return view.getY();
    }

    public static float N0(View view) {
        if (view.getTag(2131296421) != null) {
            return view.getBottom();
        }
        return view.getY() + view.getHeight();
    }

    private int[] getDrawableStateForSelector() {
        int[] onCreateDrawableState = onCreateDrawableState(1);
        onCreateDrawableState[onCreateDrawableState.length - 1] = 16842919;
        return onCreateDrawableState;
    }

    public void A1(int i, float f, boolean z) {
        vb vbVar = new vb((byte) 10);
        SparseIntArray sparseIntArray = new SparseIntArray();
        Pair pair = new Pair(new q(this, vbVar, sparseIntArray, (byte) 3), new v42(sparseIntArray, (byte) 8));
        B1((rhe) pair.first, (rhe) pair.second, i, f, z);
    }

    public final void B1(rhe rheVar, rhe rheVar2, int i, float f, boolean z) {
        ui9 ui9Var = new ui9(this, (byte) 3);
        qsd.l(this, 20, ord.d6, this.r2);
        this.L2 = rheVar;
        this.M2 = rheVar2;
        this.S2 = i;
        this.T2 = z;
        this.P2 = f;
        this.Q2 = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.R2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        this.N2 = ui9Var;
        m1();
    }

    public boolean C1(View view) {
        return true;
    }

    public boolean E1() {
        return this.K;
    }

    public final void F1() {
        vn9 vn9Var = this.h1;
        if (vn9Var != null) {
            vn9Var.updateColors();
        }
    }

    public final void G1() {
        View view;
        int i = this.G1;
        if (i != -1 && (view = this.H1) != null) {
            t1(i, view);
            invalidate();
        }
    }

    @Override
    public final View H(float f, float f2) {
        float f4;
        float f5;
        int childCount = getChildCount();
        for (int i = 0; i < 2; i++) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                if ((!(childAt instanceof wf2) && !(childAt instanceof zn1)) || childAt.getVisibility() != 4) {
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

    public final void H1() {
        e4a e4aVar = this.F1;
        if (e4aVar != null && e4aVar.isStateful()) {
            if (this.P1 != null) {
                if (this.F1.setState(getDrawableStateForSelector())) {
                    invalidateDrawable(this.F1);
                }
            } else if (this.X1 == null) {
                this.F1.setState(StateSet.NOTHING);
            }
        }
    }

    @Override
    public final void I0() {
        try {
            super.I0();
        } catch (NullPointerException unused) {
        }
    }

    public final void J0(Runnable runnable) {
        this.H2.b.add(new wz3(runnable, (byte) 2));
    }

    public final void K0(iza izaVar, FrameLayout.LayoutParams layoutParams) {
        af6 af6Var = this.f1;
        if (af6Var == null) {
            af6Var = new af6((byte) 17, getContext(), this);
            this.f1 = af6Var;
        }
        af6Var.addView(izaVar, layoutParams);
    }

    public boolean L0(float f) {
        return true;
    }

    public boolean M0(View view) {
        return true;
    }

    public boolean O0(View view, float f, float f2) {
        return true;
    }

    public final void P0(boolean z) {
        e25 e25Var = this.g1;
        if (e25Var != null) {
            an.r(e25Var);
            this.g1 = null;
        }
        View view = this.P1;
        if (view != null) {
            if (z) {
                s1(view, 0.0f, 0.0f, false);
            }
            this.P1 = null;
            v1(view, null);
        }
        this.I1.setEmpty();
        go9 go9Var = this.U1;
        if (go9Var != null) {
            an.r(go9Var);
            this.U1 = null;
        }
        this.R1 = false;
    }

    public void Q0(Canvas canvas, RectF rectF, long j) {
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            zo9 b0 = b0(i);
            if ((b0 instanceof av5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                ((av5) b0).e(canvas, rectF);
            }
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            float x = childAt.getX();
            float y = childAt.getY();
            if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                this.E2 = true;
                o(canvas, childAt, j);
                this.E2 = false;
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        if (!this.k1) {
            int i2 = 0;
            if (getAdapter() != null && this.e1 != null) {
                boolean Z0 = Z0();
                if (Z0) {
                    i = 0;
                } else {
                    i = 8;
                }
                if (!this.a2 || !pxa.c()) {
                    z = false;
                }
                if (z) {
                    if (this.D2 != i) {
                        this.D2 = i;
                        View view = this.e1;
                        if (i == 0) {
                            view.animate().setListener(null).cancel();
                            if (this.e1.getVisibility() == 8) {
                                this.e1.setVisibility(0);
                                this.e1.setAlpha(0.0f);
                                if (this.b2) {
                                    this.e1.setScaleX(0.7f);
                                    this.e1.setScaleY(0.7f);
                                }
                            }
                            this.e1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else if (view.getVisibility() != 8) {
                            ViewPropertyAnimator alpha = this.e1.animate().alpha(0.0f);
                            if (this.b2) {
                                alpha.scaleY(0.7f).scaleX(0.7f);
                            }
                            alpha.setDuration(150L).setListener(new e59(this, (byte) 9)).start();
                        }
                    }
                } else {
                    this.D2 = i;
                    this.e1.setVisibility(i);
                    this.e1.setAlpha(1.0f);
                }
                if (this.C1) {
                    if (!h1() || !this.X2) {
                        if (Z0) {
                            i2 = 4;
                        }
                        if (getVisibility() != i2) {
                            setVisibility(i2);
                        }
                        this.Y1 = true;
                    }
                }
            } else if (this.Y1 && getVisibility() != 0) {
                setVisibility(0);
                this.Y1 = false;
            }
        }
    }

    public final void S0(boolean z) {
        vn9 vn9Var;
        int paddingTop;
        pp9 W;
        vn9 vn9Var2;
        View view;
        boolean z2;
        int i;
        pp9 W2;
        int b;
        int S;
        boolean z3;
        int i2;
        int i3;
        if (((this.M1 || z) && this.h1 != null) || (this.A1 != 0 && this.i1 != null)) {
            ap9 layoutManager = getLayoutManager();
            if (layoutManager instanceof xh6) {
                xh6 xh6Var = (xh6) layoutManager;
                if (xh6Var.o) {
                    if (this.i1 != null) {
                        if (this.A1 == 1) {
                            paddingTop = 0;
                        } else {
                            paddingTop = getPaddingTop();
                        }
                        int i4 = this.A1;
                        float f = 32.0f;
                        int i5 = Integer.MAX_VALUE;
                        if (i4 != 1 && i4 != 3) {
                            if (i4 == 2) {
                                this.p1 = 0.0f;
                                if (this.i1.b() != 0) {
                                    int childCount = getChildCount();
                                    int i6 = 0;
                                    int i7 = Integer.MAX_VALUE;
                                    View view2 = null;
                                    View view3 = null;
                                    for (int i8 = 0; i8 < childCount; i8++) {
                                        View childAt = getChildAt(i8);
                                        int bottom = childAt.getBottom();
                                        if (bottom > this.y1 + paddingTop) {
                                            if (bottom < i5) {
                                                view3 = childAt;
                                                i5 = bottom;
                                            }
                                            i6 = Math.max(i6, bottom);
                                            if (bottom >= an.M(32.0f) + this.y1 + paddingTop && bottom < i7) {
                                                view2 = childAt;
                                                i7 = bottom;
                                            }
                                        }
                                    }
                                    if (view3 != null && (W2 = W(view3)) != null && (S = this.i1.S((b = W2.b()))) >= 0) {
                                        if (this.u1 != S || this.t1 == null) {
                                            View view4 = this.t1;
                                            if (view4 == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            View T = this.i1.T(S, view4);
                                            if (z3) {
                                                a1(T, false);
                                            }
                                            this.t1 = T;
                                            T.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0));
                                            View view5 = this.t1;
                                            view5.layout(0, 0, view5.getMeasuredWidth(), this.t1.getMeasuredHeight());
                                            this.u1 = S;
                                        }
                                        if (this.t1 != null && view2 != null && view2.getClass() != this.t1.getClass()) {
                                            this.p1 = 1.0f;
                                        }
                                        int M = this.i1.M(S);
                                        int Q = this.i1.Q(b);
                                        if (i6 != 0 && i6 < getMeasuredHeight() - getPaddingBottom()) {
                                            i2 = -paddingTop;
                                        } else {
                                            i2 = this.y1;
                                        }
                                        int i9 = M - 1;
                                        View view6 = this.t1;
                                        if (Q == i9) {
                                            int height = view6.getHeight();
                                            int height2 = view3.getHeight() + ((view3.getTop() - paddingTop) - this.y1);
                                            if (height2 < height) {
                                                i3 = height2 - height;
                                            } else {
                                                i3 = paddingTop;
                                            }
                                            View view7 = this.t1;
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
                            int i13 = this.y1;
                            if (bottom2 > i13 + paddingTop) {
                                if (bottom2 < i5) {
                                    view8 = childAt2;
                                    i5 = bottom2;
                                }
                                if (bottom2 >= an.M(f2) + i13 + paddingTop && bottom2 < i12) {
                                    i12 = bottom2;
                                }
                            }
                            i11++;
                            f = f2;
                        }
                        if (view8 != null && (W = W(view8)) != null) {
                            int b2 = W.b();
                            int abs = Math.abs(xh6Var.M0() - b2) + 1;
                            if ((this.M1 || z) && (vn9Var2 = this.h1) != null && !vn9Var2.n && (getAdapter() instanceof wn9)) {
                                this.h1.setProgress(Math.min(1.0f, b2 / ((this.i1.b() - abs) + 1)));
                            }
                            this.s1.addAll(this.r1);
                            this.r1.clear();
                            if (this.i1.b() != 0) {
                                if (this.u1 != b2 || this.v1 != abs) {
                                    this.u1 = b2;
                                    this.v1 = abs;
                                    this.x1 = 1;
                                    int S2 = this.i1.S(b2);
                                    this.w1 = S2;
                                    int M2 = (this.i1.M(S2) + b2) - this.i1.Q(b2);
                                    while (M2 < b2 + abs) {
                                        M2 += this.i1.M(this.w1 + this.x1);
                                        this.x1++;
                                    }
                                }
                                if (this.A1 != 3) {
                                    int i14 = b2;
                                    for (int i15 = this.w1; i15 < this.w1 + this.x1; i15++) {
                                        if (!this.s1.isEmpty()) {
                                            view = (View) this.s1.get(0);
                                            this.s1.remove(0);
                                        } else {
                                            view = null;
                                        }
                                        if (view == null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        View T2 = this.i1.T(i15, view);
                                        if (z2) {
                                            a1(T2, false);
                                        }
                                        this.r1.add(T2);
                                        int M3 = this.i1.M(i15);
                                        if (i15 == this.w1) {
                                            int Q2 = this.i1.Q(i14);
                                            if (Q2 == M3 - 1) {
                                                T2.setTag(Integer.valueOf((-T2.getHeight()) + paddingTop));
                                            } else if (Q2 == M3 - 2) {
                                                View childAt3 = getChildAt(i14 - b2);
                                                if (childAt3 != null) {
                                                    i = childAt3.getTop() + paddingTop;
                                                } else {
                                                    i = -an.M(100.0f);
                                                }
                                                T2.setTag(Integer.valueOf(Math.min(i, 0)));
                                            } else {
                                                T2.setTag(0);
                                            }
                                            i14 = (M3 - this.i1.Q(b2)) + i14;
                                        } else {
                                            View childAt4 = getChildAt(i14 - b2);
                                            if (childAt4 != null) {
                                                T2.setTag(Integer.valueOf(childAt4.getTop() + paddingTop));
                                            } else {
                                                T2.setTag(Integer.valueOf(-an.M(100.0f)));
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
                    int K0 = xh6Var.K0();
                    xh6Var.M0();
                    if (K0 != -1) {
                        if ((this.M1 || z) && (vn9Var = this.h1) != null && !vn9Var.n) {
                            to9 adapter = getAdapter();
                            if (adapter instanceof wn9) {
                                wn9 wn9Var = (wn9) adapter;
                                float H = wn9Var.H(this);
                                this.h1.setIsVisible(wn9Var.E(this));
                                this.h1.setProgress(Math.min(1.0f, H));
                                this.h1.b(false);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void T0(float f, float f2) {
        boolean z;
        qh7 qh7Var;
        int size;
        int measuredHeight = getMeasuredHeight();
        int[] iArr = this.o2;
        float min = Math.min(measuredHeight - iArr[1], Math.max(f2, iArr[0]));
        float min2 = Math.min(getMeasuredWidth(), Math.max(f, 0.0f));
        for (int i = 0; i < getChildCount(); i++) {
            x94 x94Var = this.j2;
            int[] iArr2 = this.o2;
            rx1 rx1Var = (rx1) x94Var.e;
            iArr2[0] = (int) rx1Var.Y9;
            iArr2[1] = rx1Var.kb;
            View childAt = getChildAt(i);
            RectF rectF = an.P;
            rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getMeasuredWidth() + childAt.getLeft(), childAt.getMeasuredHeight() + childAt.getTop());
            if (rectF.contains(min2, min)) {
                int V = RecyclerView.V(childAt);
                int i2 = this.i2;
                if (i2 != V) {
                    int i3 = this.h2;
                    if (i2 <= i3 && V <= i3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    rx1 rx1Var2 = (rx1) this.j2.e;
                    zv1 zv1Var = rx1Var2.H0;
                    ArrayList arrayList = rx1Var2.R6;
                    int i4 = V - zv1Var.N;
                    if (i4 >= 0 && i4 < arrayList.size()) {
                        vh7 vh7Var = (vh7) arrayList.get(i4);
                        if (vh7Var.U == xd2.a && vh7Var.J2() && (qh7Var = (qh7) rx1Var2.U6.f(vh7Var.g1())) != null) {
                            ArrayList arrayList2 = qh7Var.d;
                            if (z) {
                                size = 0;
                            } else {
                                size = arrayList2.size() - 1;
                            }
                            V = arrayList.indexOf((vh7) arrayList2.get(size)) + rx1Var2.H0.N;
                        }
                    }
                    int i5 = this.i2;
                    if (z) {
                        if (V > i5) {
                            if (!this.j2.b) {
                                for (int i6 = i5 + 1; i6 <= V; i6++) {
                                    if (i6 != this.h2 && this.j2.b(i6)) {
                                        this.j2.k(min2, min, i6, true);
                                    }
                                }
                            }
                        } else {
                            while (i5 > V) {
                                if (i5 != this.h2 && this.j2.b(i5)) {
                                    this.j2.k(min2, min, i5, false);
                                }
                                i5--;
                            }
                        }
                    } else if (V > i5) {
                        while (i5 < V) {
                            if (i5 != this.h2 && this.j2.b(i5)) {
                                this.j2.k(min2, min, i5, false);
                            }
                            i5++;
                        }
                    } else if (!this.j2.b) {
                        for (int i7 = i5 - 1; i7 >= V; i7--) {
                            if (i7 != this.h2 && this.j2.b(i7)) {
                                this.j2.k(min2, min, i7, true);
                            }
                        }
                    }
                }
                if (!this.j2.b) {
                    this.i2 = V;
                    return;
                }
                return;
            }
        }
    }

    public final void U0(Canvas canvas, View view) {
        boolean z;
        boolean z2;
        if (this.V2 == null && view != null && C1(view) && ((Boolean) this.K2.a.a(view)).booleanValue() && p1(view)) {
            int U = RecyclerView.U(view);
            boolean z3 = false;
            if (U == -1) {
                z2 = false;
                z = false;
            } else {
                View b1 = b1(U - 1);
                View b12 = b1(U + 1);
                if (b1 != null && p1(b1)) {
                    z = true;
                } else {
                    z = false;
                }
                if (b12 != null && p1(b12)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            RectF rectF = an.P;
            rectF.set(view.getX(), Math.max((-this.P2) - this.U2, D1(view)), view.getX() + view.getWidth(), Math.min(getHeight() + this.P2, N0(view)));
            if (z && z2) {
                if (D1(view) >= rectF.top) {
                    z = true;
                } else {
                    z = false;
                }
                if (N0(view) <= rectF.bottom) {
                    z3 = true;
                }
                if (!z || !z3) {
                    z2 = z3;
                } else {
                    return;
                }
            }
            if (!z) {
                Path path = this.b3;
                if (!z2) {
                    path.rewind();
                    Path path2 = this.b3;
                    float f = this.P2;
                    path2.addRoundRect(rectF, f, f, Path.Direction.CW);
                    canvas.clipPath(this.b3);
                    return;
                }
                path.rewind();
                this.b3.addRoundRect(rectF, this.Q2, Path.Direction.CW);
                canvas.clipPath(this.b3);
            } else if (!z2) {
                this.b3.rewind();
                this.b3.addRoundRect(rectF, this.R2, Path.Direction.CW);
                canvas.clipPath(this.b3);
            }
        }
    }

    public final void V0(float f, float f2, float f4, Canvas canvas, RectF rectF) {
        Paint paint = f3;
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        paint.setColor(ord.q1(f4, ord.u0(ord.X5, this.r2)));
        if (f <= 0.0f && f2 <= 0.0f) {
            canvas.drawRect(rectF, paint);
        } else if (f == f2) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Path path = g3;
            path.rewind();
            float[] fArr = h3;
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

    public final void W0(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        float f;
        float f2;
        if (view != null && view2 != null) {
            float f4 = 0.0f;
            if (view2 instanceof h96) {
                f = ((h96) view2).getBottomInfoMargin();
            } else {
                f = 0.0f;
            }
            RectF rectF = an.P;
            float left = view.getLeft();
            float f5 = (-this.P2) - this.U2;
            float D1 = D1(view);
            if (z) {
                f2 = this.P2;
            } else {
                f2 = 0.0f;
            }
            float max = Math.max(f5, D1 - f2);
            float right = view.getRight();
            float height = getHeight() + this.P2;
            float N0 = N0(view2);
            if (z2) {
                f4 = this.P2;
            }
            rectF.set(left, max, right, Math.min(height, (N0 + f4) - f));
            if (rectF.bottom >= rectF.top) {
                float f6 = this.P2;
                this.N2.j(canvas, rectF, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(view.getAlpha()));
            }
        }
    }

    public final void X0(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo9.X0(android.graphics.Canvas):void");
    }

    public final void Y0(Canvas canvas) {
        e4a e4aVar;
        gy2 gy2Var;
        View view;
        Rect rect = this.I1;
        if (!rect.isEmpty() && (e4aVar = this.F1) != null) {
            int i = this.K1;
            if ((i == -2 || i == this.G1) && this.H1 != null) {
                if (getAdapter() instanceof no9) {
                    ((no9) getAdapter()).getClass();
                }
                this.F1.setBounds(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
            } else {
                e4aVar.setBounds(rect);
            }
            canvas.save();
            int i2 = this.K1;
            if ((i2 == -2 || i2 == this.G1) && (gy2Var = this.q2) != null) {
                gy2Var.accept(canvas);
            }
            int i3 = this.K1;
            if ((i3 == -2 || i3 == this.G1) && (view = this.H1) != null) {
                canvas.translate(view.getX() - rect.left, this.H1.getY() - rect.top);
                this.F1.setAlpha((int) (this.H1.getAlpha() * 255.0f));
            }
            if (this.K2 != null) {
                canvas.save();
                U0(canvas, this.H1);
                this.F1.draw(canvas);
                canvas.restore();
            } else {
                this.F1.draw(canvas);
            }
            canvas.restore();
        }
    }

    public boolean Z0() {
        if (getAdapter() != null && !this.Z1 && getAdapter().b() == 0) {
            return true;
        }
        return false;
    }

    public void a(tyb tybVar, RectF rectF) {
        if (Build.VERSION.SDK_INT < 29) {
            tybVar.b = true;
        } else if (f1() && getOverScrollMode() != 2) {
            tybVar.b = true;
        } else {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                zo9 b0 = b0(i);
                if ((b0 instanceof av5) && ((b0 != this.K2 && b0 != this.V2) || this.J2)) {
                    ((av5) b0).a(tybVar, rectF);
                }
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    tybVar.getClass();
                    tx1.a(tybVar, childAt);
                }
            }
        }
    }

    public final void a1(View view, boolean z) {
        if (view != null) {
            if (!view.isLayoutRequested() && !z) {
                return;
            }
            int i = this.A1;
            if (i == 1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else if (i == 2) {
                try {
                    view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final View b1(int i) {
        if (i != -1) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U != -1 && U == i) {
                    return childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final Drawable c1(View view, boolean z) {
        boolean z2;
        boolean z3;
        if (view.getParent() == this && h1() && p1(view)) {
            int U = RecyclerView.U(view);
            boolean z4 = true;
            if (U == -1) {
                z3 = false;
                z2 = false;
            } else {
                View b1 = b1(U - 1);
                View b12 = b1(U + 1);
                if (b1 != null && p1(b1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (b12 != null && p1(b12)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            RectF rectF = new RectF();
            rectF.set(view.getX(), Math.max(0.0f, D1(view)), view.getX() + view.getWidth(), Math.min(getHeight(), N0(view)));
            if (z2 && z3 && !z) {
                if (D1(view) >= rectF.top) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (N0(view) > rectF.bottom) {
                    z4 = false;
                }
                if (z2 && z4) {
                    return ord.Z(0, ord.u0(ord.X5, this.r2));
                }
                z3 = z4;
            }
            Path path = new Path();
            if ((!z2 && !z3) || z) {
                path.rewind();
                float f = this.P2;
                path.addRoundRect(rectF, f, f, Path.Direction.CW);
            } else if (!z2) {
                path.rewind();
                path.addRoundRect(rectF, this.Q2, Path.Direction.CW);
            } else if (!z3) {
                path.rewind();
                path.addRoundRect(rectF, this.R2, Path.Direction.CW);
            }
            return new un9(this, view, path, rectF);
        }
        return null;
    }

    @Override
    public final boolean canScrollVertically(int i) {
        if (this.V1 && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    public Integer d1(int i) {
        g45 g45Var = this.z2;
        if (g45Var != null) {
            return (Integer) g45Var.k(Integer.valueOf(i));
        }
        return null;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        View view;
        float f;
        tn9 tn9Var = this.p2;
        if (tn9Var != null) {
            oo9 oo9Var = tn9Var.a;
            if (tn9Var.d || tn9Var.e) {
                for (int i = 0; i < oo9Var.getChildCount(); i++) {
                    View childAt = oo9Var.getChildAt(i);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && !tn9Var.c.contains(childAt)) {
                        Float f2 = (Float) tn9Var.b.get(U, null);
                        if (f2 == null) {
                            childAt.setAlpha(1.0f);
                        } else {
                            childAt.setAlpha(f2.floatValue());
                        }
                    }
                }
                tn9Var.d = false;
            }
        }
        if (this.W0 && this.D1) {
            Y0(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.W0 && !this.D1) {
            Y0(canvas);
        }
        af6 af6Var = this.f1;
        if (af6Var != null) {
            af6Var.draw(canvas);
        }
        if (!this.B1) {
            int i2 = this.A1;
            float f4 = 0.0f;
            if (i2 == 1) {
                if (this.i1 != null && !this.r1.isEmpty()) {
                    for (int i3 = 0; i3 < this.r1.size(); i3++) {
                        View view2 = (View) this.r1.get(i3);
                        int save = canvas.save();
                        int intValue = ((Integer) view2.getTag()).intValue();
                        if (qo6.a0) {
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
            } else if (i2 == 2 && this.i1 != null && (view = this.t1) != null && view.getAlpha() != 0.0f) {
                int save2 = canvas.save();
                int intValue2 = ((Integer) this.t1.getTag()).intValue();
                if (qo6.a0) {
                    f4 = getWidth() - this.t1.getWidth();
                }
                canvas.translate(f4, intValue2);
                Drawable drawable = this.n1;
                if (drawable != null) {
                    drawable.setBounds(0, this.t1.getMeasuredHeight(), getWidth(), this.n1.getIntrinsicHeight() + this.t1.getMeasuredHeight());
                    this.n1.setAlpha((int) (this.o1 * 255.0f));
                    this.n1.draw(canvas);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long min = Math.min(20L, elapsedRealtime - this.q1);
                    this.q1 = elapsedRealtime;
                    float f5 = this.o1;
                    float f6 = this.p1;
                    if (f5 < f6) {
                        float f7 = (((float) min) / 180.0f) + f5;
                        this.o1 = f7;
                        if (f7 > f6) {
                            this.o1 = f6;
                        }
                        invalidate();
                    } else if (f5 > f6) {
                        float f8 = f5 - (((float) min) / 180.0f);
                        this.o1 = f8;
                        if (f8 < f6) {
                            this.o1 = f6;
                        }
                        invalidate();
                    }
                }
                canvas.clipRect(0, 0, getWidth(), this.t1.getMeasuredHeight());
                this.t1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.B2 == 0 && this.C2) {
                setOverScrollMode(0);
            }
            this.B2++;
        } else if (action == 1 || action == 3) {
            int i = this.B2 - 1;
            this.B2 = i;
            if (i == 0 && this.C2) {
                setOverScrollMode(2);
            }
        }
        vn9 fastScroll = getFastScroll();
        if ((fastScroll != null && fastScroll.e0 && fastScroll.p0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || (this.i1 != null && (view = this.t1) != null && view.getAlpha() != 0.0f && this.t1.dispatchTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K2 != null && !this.E2) {
            canvas.save();
            U0(canvas, view);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        H1();
    }

    public void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f1() && getOverScrollMode() != 2) {
            if (this.I2 == null) {
                this.I2 = new Matrix();
            }
            int save = canvas.save();
            Matrix matrix = getMatrix();
            if (!matrix.isIdentity() && matrix.invert(this.I2)) {
                canvas.concat(this.I2);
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
        Q0(canvas, rectF, uptimeMillis);
    }

    public final boolean e1(int i, View view) {
        int U;
        if (view != null && i <= 0 && getAdapter() != null && this.M2 != null && (U = RecyclerView.U(view)) != -1 && U != 0) {
            return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U - 1)))).booleanValue();
        }
        return false;
    }

    public final boolean f1() {
        xz3[] xz3VarArr;
        for (xz3 xz3Var : this.H2.a) {
            if (xz3Var != null && xz3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g1(int i, View view) {
        int U;
        if (view != null && i >= getChildCount() - 1 && getAdapter() != null && this.M2 != null && (U = RecyclerView.U(view)) != -1 && U != getAdapter().b() - 1) {
            return ((Boolean) this.M2.a(Integer.valueOf(getAdapter().d(U + 1)))).booleanValue();
        }
        return false;
    }

    public View getEmptyView() {
        return this.e1;
    }

    public vn9 getFastScroll() {
        return this.h1;
    }

    public ArrayList<View> getHeaders() {
        return this.r1;
    }

    public ArrayList<View> getHeadersCache() {
        return this.s1;
    }

    public co9 getOnItemClickListener() {
        return this.X0;
    }

    public fp9 getOnScrollListener() {
        return this.c1;
    }

    public View getPinnedHeader() {
        return this.t1;
    }

    public View getPressedChildView() {
        return this.P1;
    }

    public int getSectionColorForDecoration() {
        return ord.u0(ord.X5, this.r2);
    }

    public int getSectionsBackgroundColorForDecoration() {
        return gr2.p(ord.u0(this.Z2, this.r2), 255);
    }

    public boolean getSectionsDrawBackground() {
        return this.X2;
    }

    public int getSectionsOverscanTop() {
        return this.U2;
    }

    public Drawable getSelectorDrawable() {
        return this.F1;
    }

    public int getSelectorDrawableColor() {
        return this.y2;
    }

    public Rect getSelectorRect() {
        return this.I1;
    }

    public ViewParent getTouchParent() {
        return null;
    }

    public final boolean h1() {
        if (this.K2 == null && this.V2 == null) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i1() {
        if (!this.k1) {
            this.k1 = true;
            if (getVisibility() != 8) {
                setVisibility(8);
            }
            View view = this.e1;
            if (view != null && view.getVisibility() != 8) {
                this.e1.setVisibility(8);
            }
        }
    }

    public final void j1(boolean z) {
        View view = this.P1;
        if (view != null) {
            s1(view, 0.0f, 0.0f, false);
            this.P1 = null;
            if (z) {
                v1(view, null);
            }
        }
        if (!z) {
            this.F1.setState(StateSet.NOTHING);
            this.I1.setEmpty();
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        e4a e4aVar = this.F1;
        if (e4aVar != null) {
            e4aVar.jumpToCurrentState();
        }
    }

    @Override
    public void k0(View view) {
        if (getAdapter() instanceof no9) {
            pp9 J = J(view);
            if (J != null) {
                view.setEnabled(((no9) getAdapter()).D(J));
                if (this.s2) {
                    view.setAccessibilityDelegate(this.t2);
                    return;
                }
                return;
            }
            return;
        }
        view.setEnabled(false);
        view.setAccessibilityDelegate(null);
    }

    public final void k1(zn9 zn9Var) {
        l1(zn9Var, 700, true);
    }

    public final void l1(zn9 zn9Var, int i, boolean z) {
        d99 d99Var = this.X1;
        if (d99Var != null) {
            an.r(d99Var);
            this.X1 = null;
        }
        pp9 N = N(zn9Var.run());
        if (N != null) {
            View view = N.a;
            int c = N.c();
            this.A2 = c;
            t1(c, view);
            e4a e4aVar = this.F1;
            if (e4aVar != null) {
                Drawable current = e4aVar.getCurrent();
                if (current instanceof TransitionDrawable) {
                    if (this.Z0 == null && this.Y0 == null) {
                        ((TransitionDrawable) current).resetTransition();
                    } else {
                        ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                    }
                }
                this.F1.setHotspot(view.getMeasuredWidth() / 2, view.getMeasuredHeight() / 2);
            }
            e4a e4aVar2 = this.F1;
            if (e4aVar2 != null && e4aVar2.isStateful() && this.F1.setState(getDrawableStateForSelector())) {
                invalidateDrawable(this.F1);
            }
            if (i > 0) {
                this.W1 = null;
                d99 d99Var2 = new d99(this, (byte) 21);
                this.X1 = d99Var2;
                an.i3(d99Var2, i);
            }
        } else if (z) {
            this.W1 = zn9Var;
        }
    }

    public final void m1() {
        rhe rheVar;
        ui9 ui9Var;
        zo9 zo9Var = this.K2;
        if (zo9Var != null) {
            v0(zo9Var);
            this.K2 = null;
        }
        zo9 zo9Var2 = this.V2;
        if (zo9Var2 != null) {
            v0(zo9Var2);
            this.V2 = null;
        }
        rhe rheVar2 = this.L2;
        if (rheVar2 != null && (rheVar = this.M2) != null && (ui9Var = this.N2) != null) {
            boolean z = this.W2;
            int i = this.S2;
            if (!z) {
                rm0 rm0Var = new rm0(this, rheVar2, rheVar, i, this.P2, ui9Var, this.T2, this.X2, this.Y2);
                this.V2 = rm0Var;
                i(rm0Var);
                return;
            }
            ao9 ao9Var = new ao9(this, rheVar2, i, this.T2);
            this.K2 = ao9Var;
            i(ao9Var);
        }
    }

    public void n1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hrd) {
                ((hrd) childAt).updateColors();
            }
            childAt.invalidate();
        }
    }

    public final boolean o1(int i) {
        if (this.O2 != null && i >= 0) {
            for (int i2 = 0; i2 < this.O2.size(); i2++) {
                long longValue = ((Long) this.O2.get(i2)).longValue();
                Typeface typeface = an.a;
                int i3 = (int) (longValue >> 32);
                int i4 = (int) longValue;
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        vn9 vn9Var = this.h1;
        if (vn9Var != null && vn9Var.getParent() != getParent()) {
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            ((ViewGroup) getParent()).addView(this.h1);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G1 = -1;
        this.H1 = null;
        this.I1.setEmpty();
        tn9 tn9Var = this.p2;
        if (tn9Var != null) {
            tn9Var.a();
        }
        if (this.x2) {
            this.x2 = false;
            e38.e().k(e38.m1, 512);
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (this.S1) {
                w1(this, true);
            }
            if (this.d1 != null || super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q1(i2);
        S0(false);
        zn9 zn9Var = this.W1;
        if (zn9Var != null) {
            l1(zn9Var, 700, false);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        r1();
        this.e2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        super.onSizeChanged(i, i2, i3, i4);
        af6 af6Var = this.f1;
        if (af6Var != null) {
            af6Var.requestLayout();
        }
        int i5 = this.A1;
        if (i5 == 1) {
            if (this.i1 != null && !this.r1.isEmpty()) {
                for (int i6 = 0; i6 < this.r1.size(); i6++) {
                    a1((View) this.r1.get(i6), true);
                }
            }
        } else if (i5 == 2 && this.i1 != null && (view = this.t1) != null) {
            a1(view, true);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        vn9 vn9Var = this.h1;
        if (vn9Var != null && vn9Var.n) {
            return false;
        }
        boolean z = this.f2;
        ak7 ak7Var = this.G2;
        if (z && motionEvent.getAction() != 0 && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (this.m2 == Float.MAX_VALUE && this.n2 == Float.MAX_VALUE) {
                this.m2 = motionEvent.getX();
                this.n2 = motionEvent.getY();
            }
            if (!this.g2 && Math.abs(motionEvent.getY() - this.n2) > this.e2) {
                this.g2 = true;
                w1(this, true);
            }
            if (this.g2) {
                T0(motionEvent.getX(), motionEvent.getY());
                x94 x94Var = this.j2;
                int[] iArr = this.o2;
                rx1 rx1Var = (rx1) x94Var.e;
                iArr[0] = (int) rx1Var.Y9;
                iArr[1] = rx1Var.kb;
                if (motionEvent.getY() > (getMeasuredHeight() - an.M(56.0f)) - this.o2[1] && (this.i2 >= this.h2 || !this.j2.b)) {
                    this.l2 = false;
                    if (!this.k2) {
                        this.k2 = true;
                        an.r(ak7Var);
                        an.h3(ak7Var);
                        return true;
                    }
                } else if (motionEvent.getY() < an.M(56.0f) + this.o2[0] && (this.i2 <= this.h2 || !this.j2.b)) {
                    this.l2 = true;
                    if (!this.k2) {
                        this.k2 = true;
                        an.r(ak7Var);
                        an.h3(ak7Var);
                        return true;
                    }
                } else {
                    this.k2 = false;
                    an.r(ak7Var);
                }
            }
            return true;
        }
        this.m2 = Float.MAX_VALUE;
        this.n2 = Float.MAX_VALUE;
        this.f2 = false;
        this.g2 = false;
        w1(this, false);
        this.k2 = false;
        an.r(ak7Var);
        return super.onTouchEvent(motionEvent);
    }

    public final boolean p1(View view) {
        rm0 rm0Var = this.V2;
        if (rm0Var != null) {
            return rm0Var.t(view);
        }
        ao9 ao9Var = this.K2;
        if (ao9Var != null && ((Boolean) ao9Var.a.a(view)).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void q1(int i) {
        int i2;
        vn9 vn9Var = this.h1;
        if (vn9Var != null) {
            this.L1 = true;
            if (vn9Var.a) {
                i2 = getPaddingTop();
            } else {
                i2 = vn9Var.l0;
            }
            int i3 = i + i2;
            vn9 vn9Var2 = this.h1;
            if (vn9Var2.k0) {
                vn9Var2.layout(0, i3, vn9Var2.getMeasuredWidth(), this.h1.getMeasuredHeight() + i3);
            } else {
                int measuredWidth = getMeasuredWidth() - this.h1.getMeasuredWidth();
                vn9 vn9Var3 = this.h1;
                vn9Var3.layout(measuredWidth, i3, vn9Var3.getMeasuredWidth() + measuredWidth, this.h1.getMeasuredHeight() + i3);
            }
            this.L1 = false;
        }
    }

    public final void r1() {
        int i;
        vn9 vn9Var = this.h1;
        if (vn9Var != null && vn9Var.getLayoutParams() != null) {
            vn9 vn9Var2 = this.h1;
            if (vn9Var2.a) {
                i = getPaddingTop();
            } else {
                i = vn9Var2.l0;
            }
            int measuredHeight = (getMeasuredHeight() - i) - getPaddingBottom();
            this.h1.getLayoutParams().height = measuredHeight;
            this.h1.measure(View.MeasureSpec.makeMeasureSpec(an.M(132.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    @Override
    public void requestLayout() {
        if (!this.Z1 && !this.F2) {
            super.requestLayout();
        }
    }

    public void s1(View view, float f, float f2, boolean z) {
        if (!this.l1 && view != null) {
            view.setPressed(z);
        }
    }

    public void setAccessibilityEnabled(boolean z) {
        this.s2 = z;
    }

    @Override
    public void setAdapter(to9 to9Var) {
        to9 adapter = getAdapter();
        vh5 vh5Var = this.v2;
        if (adapter != null) {
            adapter.a.unregisterObserver(vh5Var);
        }
        ArrayList arrayList = this.r1;
        if (arrayList != null) {
            arrayList.clear();
            this.s1.clear();
        }
        this.u1 = -1;
        this.G1 = -1;
        this.H1 = null;
        this.I1.setEmpty();
        this.t1 = null;
        if (to9Var instanceof jo9) {
            this.i1 = (jo9) to9Var;
        } else {
            this.i1 = null;
        }
        super.setAdapter(to9Var);
        if (to9Var != null) {
            to9Var.B(vh5Var);
        }
        R0(false);
    }

    public void setAllowItemsInteractionDuringAnimation(boolean z) {
        this.m1 = z;
    }

    public void setAllowStopHeaveOperations(boolean z) {
        this.z1 = z;
    }

    public void setBitmapSectionsBackgroundColorKey(int i) {
        if (this.Z2 == i) {
            return;
        }
        this.Z2 = i;
        invalidate();
    }

    public void setCaptureSectionsDecoratorAllowed(boolean z) {
        this.J2 = z;
        if (z) {
            setLegacySections(false);
        }
    }

    public void setDisableHighlightState(boolean z) {
        this.l1 = z;
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.S1 = z;
    }

    public void setDrawSelection(boolean z) {
        this.W0 = z;
    }

    public void setDrawSelectorBehind(boolean z) {
        this.D1 = z;
    }

    public void setEmptyView(View view) {
        View view2 = this.e1;
        if (view2 != view) {
            if (view2 != null) {
                view2.animate().setListener(null).cancel();
            }
            this.e1 = view;
            if (this.a2 && view != null) {
                view.setVisibility(8);
            }
            if (this.k1) {
                View view3 = this.e1;
                if (view3 != null) {
                    this.D2 = 8;
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            this.D2 = -1;
            R0(false);
        }
    }

    public void setFastScrollEnabled(int i) {
        this.h1 = new vn9(this, getContext(), i);
        if (getParent() != null) {
            ((ViewGroup) getParent()).addView(this.h1);
        }
    }

    public void setFastScrollVisible(boolean z) {
        int i;
        vn9 vn9Var = this.h1;
        if (vn9Var == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        vn9Var.setVisibility(i);
        this.h1.e0 = z;
    }

    public void setHideIfEmpty(boolean z) {
        this.C1 = z;
    }

    public void setInstantClick(boolean z) {
        this.T1 = z;
    }

    @Override
    public void setItemAnimator(yo9 yo9Var) {
        super.setItemAnimator(yo9Var);
    }

    public void setItemSelectorColorProvider(g45 g45Var) {
        this.z2 = g45Var;
    }

    public void setItemsEnterAnimator(tn9 tn9Var) {
        this.p2 = tn9Var;
    }

    public void setLegacySections(boolean z) {
        if (this.W2 == z) {
            return;
        }
        this.W2 = z;
        m1();
        e0();
        invalidate();
    }

    public void setListSelectorColor(Integer num) {
        int intValue;
        int i;
        if (num == null) {
            if (h1()) {
                i = ord.d6;
            } else {
                i = ord.c6;
            }
            intValue = ord.u0(i, this.r2);
        } else {
            intValue = num.intValue();
        }
        this.y2 = intValue;
        ord.G1(this.F1, intValue, true);
    }

    public void setOnInterceptTouchListener(bo9 bo9Var) {
        this.d1 = bo9Var;
    }

    public void setOnItemClickListener(co9 co9Var) {
        this.X0 = co9Var;
    }

    public void setOnItemLongClickListener(eo9 eo9Var) {
        boolean z;
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.Z0 = eo9Var;
        bl3 bl3Var = this.O1;
        if (eo9Var != null) {
            z = true;
        } else {
            z = false;
        }
        l45 l45Var = (l45) bl3Var.b;
        l45Var.t = z;
        l45Var.u = longPressTimeout;
    }

    @Override
    public void setOnScrollListener(fp9 fp9Var) {
        this.c1 = fp9Var;
    }

    public void setPinnedHeaderShadowDrawable(Drawable drawable) {
        this.n1 = drawable;
    }

    public void setPinnedSectionOffsetY(int i) {
        this.y1 = i;
        invalidate();
    }

    public void setResetSelectorOnChanged(boolean z) {
        this.u2 = z;
    }

    public void setScrollEnabled(boolean z) {
        this.V1 = z;
    }

    public void setSections(boolean z) {
        A1(an.M(12.0f), an.M(16.0f), z);
    }

    public void setSectionsDrawBackground(boolean z) {
        if (this.X2 != z) {
            this.X2 = z;
            if (z) {
                setLegacySections(false);
            }
            rm0 rm0Var = this.V2;
            if (rm0Var != null) {
                oo9 oo9Var = rm0Var.a;
                if (rm0Var.O != z) {
                    rm0Var.O = z;
                    oo9Var.e0();
                    oo9Var.invalidate();
                }
                this.C1 = false;
                if (this.e1 != null) {
                    setVisibility(0);
                }
            }
        }
    }

    public void setSectionsDrawingMode(mo9 mo9Var) {
        if (this.Y2 != mo9Var) {
            this.Y2 = mo9Var;
            rm0 rm0Var = this.V2;
            if (rm0Var != null) {
                oo9 oo9Var = rm0Var.a;
                if (rm0Var.P != mo9Var) {
                    rm0Var.P = mo9Var;
                    oo9Var.e0();
                    oo9Var.invalidate();
                }
            }
        }
    }

    public void setSectionsOverscanTop(int i) {
        this.U2 = i;
    }

    public void setSectionsType(int i) {
        this.A1 = i;
        if (i != 1 && i != 3) {
            return;
        }
        this.r1 = new ArrayList();
        this.s1 = new ArrayList();
    }

    public void setSelectorDrawableColor(int i) {
        this.y2 = i;
        e4a e4aVar = this.F1;
        e4a e4aVar2 = null;
        if (e4aVar != null) {
            e4aVar.setCallback(null);
        }
        int i2 = this.E1;
        if (i2 == 8) {
            e4aVar2 = ord.W(i, this.c2, 0);
            this.F1 = e4aVar2;
        } else if (i2 == 9) {
            this.F1 = null;
        } else {
            int i3 = this.d2;
            if (i3 > 0) {
                e4aVar2 = ord.W(i, i3, i3);
                this.F1 = e4aVar2;
            } else {
                int i4 = this.c2;
                if (i4 > 0 && i2 != 1) {
                    e4aVar2 = ord.h0(i4, i4, i4, i4, 0, i, -16777216);
                    this.F1 = e4aVar2;
                } else if (i2 == 2) {
                    e4aVar2 = ord.d0(i, 2, -1);
                    this.F1 = e4aVar2;
                } else {
                    e4aVar2 = ord.d0(i, i2, i4);
                    this.F1 = e4aVar2;
                }
            }
        }
        if (e4aVar2 != null) {
            e4aVar2.setCallback(this);
        }
    }

    public void setSelectorRadius(int i) {
        this.c2 = i;
    }

    public void setSelectorTransformer(gy2 gy2Var) {
        this.q2 = gy2Var;
    }

    public void setSelectorType(int i) {
        this.E1 = i;
    }

    public void setSkipDrawSection(boolean z) {
        this.B1 = z;
    }

    public void setTopBottomSelectorRadius(int i) {
        this.d2 = i;
    }

    public void setTranslateSelector(boolean z) {
        int i;
        if (z) {
            i = -2;
        } else {
            i = -1;
        }
        this.K1 = i;
    }

    public void setTranslateSelectorPosition(int i) {
        if (i <= 0) {
            i = -1;
        }
        this.K1 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        vn9 vn9Var = this.h1;
        if (vn9Var != null) {
            vn9Var.setTranslationY(f);
        }
    }

    @Override
    public void setVerticalScrollBarEnabled(boolean z) {
        if (c3 != null) {
            super.setVerticalScrollBarEnabled(z);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.Y1 = false;
        }
    }

    public final void t1(int i, View view) {
        boolean z;
        int i2;
        int i3;
        d99 d99Var = this.X1;
        if (d99Var != null) {
            an.r(d99Var);
            this.X1 = null;
            this.W1 = null;
        }
        if (this.F1 != null) {
            if (i != this.G1) {
                z = true;
            } else {
                z = false;
            }
            if (getAdapter() instanceof no9) {
                ((no9) getAdapter()).getClass();
            }
            if (i != -1) {
                this.G1 = i;
            }
            this.H1 = view;
            if (this.E1 == 8) {
                ord.F1(this.F1, this.c2, 0);
            } else if (this.d2 > 0 && getAdapter() != null) {
                e4a e4aVar = this.F1;
                if (i == 0) {
                    i2 = this.d2;
                } else {
                    i2 = 0;
                }
                if (i == getAdapter().b() - 2) {
                    i3 = this.d2;
                } else {
                    i3 = 0;
                }
                ord.F1(e4aVar, i2, i3);
            }
            int left = view.getLeft();
            int top = view.getTop();
            int right = view.getRight();
            int bottom = view.getBottom();
            Rect rect = this.I1;
            rect.set(left, top, right, bottom);
            boolean isEnabled = view.isEnabled();
            if (this.J1 != isEnabled) {
                this.J1 = isEnabled;
            }
            if (z) {
                this.F1.setVisible(false, false);
                this.F1.setState(StateSet.NOTHING);
            }
            setListSelectorColor(d1(i));
            this.F1.setBounds(rect);
            if (z && getVisibility() == 0) {
                this.F1.setVisible(true, false);
            }
        }
    }

    public final void u1() {
        int i;
        d99 d99Var = this.X1;
        if (d99Var != null) {
            an.r(d99Var);
            this.X1.run();
            this.X1 = null;
            this.H1 = null;
            return;
        }
        this.X1 = null;
        this.W1 = null;
        View view = this.H1;
        if (view != null && (i = this.A2) != -1) {
            t1(i, view);
            e4a e4aVar = this.F1;
            if (e4aVar != null) {
                e4aVar.setState(new int[0]);
                invalidateDrawable(this.F1);
            }
            this.H1 = null;
            this.A2 = -1;
            return;
        }
        e4a e4aVar2 = this.F1;
        if (e4aVar2 != null) {
            Drawable current = e4aVar2.getCurrent();
            if (current instanceof TransitionDrawable) {
                ((TransitionDrawable) current).resetTransition();
            }
        }
        e4a e4aVar3 = this.F1;
        if (e4aVar3 != null && e4aVar3.isStateful() && this.F1.setState(StateSet.NOTHING)) {
            invalidateDrawable(this.F1);
        }
    }

    public final void v1(View view, MotionEvent motionEvent) {
        if (view != null) {
            Rect rect = this.I1;
            if (!rect.isEmpty()) {
                if (view.isEnabled()) {
                    t1(this.Q1, view);
                    e4a e4aVar = this.F1;
                    if (e4aVar != null) {
                        Drawable current = e4aVar.getCurrent();
                        if (current instanceof TransitionDrawable) {
                            ((TransitionDrawable) current).resetTransition();
                        }
                        if (motionEvent != null) {
                            this.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                        }
                    }
                } else {
                    rect.setEmpty();
                }
                H1();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.F1 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w1(oo9 oo9Var, boolean z) {
        ViewParent parent;
        if (oo9Var != null && (parent = oo9Var.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(z);
            ViewParent touchParent = getTouchParent();
            if (touchParent == null) {
                return;
            }
            touchParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void x1(int i, boolean z) {
        this.a2 = z;
        this.b2 = i;
    }

    @Override
    public final boolean y(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (this.b1) {
            fo9 fo9Var = this.a1;
            if (fo9Var != null) {
                fo9Var.j(i2);
            }
            iArr[0] = i;
            iArr[1] = i2;
            return true;
        }
        return super.y(i, i2, i3, iArr, iArr2);
    }

    public final void y1(int i, int i2, int i3, int i4) {
        if (getPaddingLeft() == i && getPaddingTop() == i2 && getPaddingRight() == i3 && getPaddingBottom() == i4) {
            return;
        }
        this.F2 = true;
        setPadding(i, i2, i3, i4);
        this.F2 = false;
    }

    public final void z1() {
        A1(an.M(12.0f), an.M(16.0f), false);
    }

    public void setOnItemClickListener(do9 do9Var) {
        this.Y0 = do9Var;
    }

    public void setOnItemLongClickListener(fo9 fo9Var) {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.a1 = fo9Var;
        bl3 bl3Var = this.O1;
        boolean z = fo9Var != null;
        l45 l45Var = (l45) bl3Var.b;
        l45Var.t = z;
        l45Var.u = longPressTimeout;
    }

    public oo9(Context context) {
        this(context, null);
    }
}
