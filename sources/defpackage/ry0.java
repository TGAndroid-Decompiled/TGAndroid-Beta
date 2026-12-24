package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class ry0 extends Dialog implements jh0 {
    public static final int g1 = 0;
    public ValueAnimator A0;
    public float B0;
    public boolean C0;
    public float D0;
    public FrameLayout E;
    public int E0;
    public boolean F;
    public int F0;
    public p1 G;
    public DialogInterface.OnDismissListener G0;
    public int H;
    public k0c H0;
    public boolean I;
    public boolean I0;
    public final boolean J;
    public boolean J0;
    public DialogInterface.OnClickListener K;
    public final qo K0;
    public CharSequence[] L;
    public byte L0;
    public int[] M;
    public boolean M0;
    public ViewGroup N;
    public ValueAnimator N0;
    public CharSequence O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public byte S0;
    public int T;
    public boolean T0;
    public boolean U;
    public boolean U0;
    public boolean V;
    public final x45 V0;
    public byte W;
    public mxa W0;
    public Integer X;
    public oh0 X0;
    public final sc Y;
    public pxa Y0;
    public boolean Z;
    public int Z0;
    public int a;
    public int a0;
    public int a1;
    public ViewGroup b;
    public boolean b0;
    public int b1;
    public final iy0 c;
    public boolean c0;
    public PorterDuffColorFilter c1;
    public boolean d;
    public boolean d0;
    public int d1;
    public int e;
    public boolean e0;
    public long e1;
    public WindowInsets f;
    public int f0;
    public e f1;
    public boolean g0;
    public boolean h;
    public final int h0;
    public final short i0;
    public final a73 j0;
    public jy0 k0;
    public boolean l0;
    public final byte m0;
    public boolean n;
    public boolean n0;
    public byte o0;
    public boolean p0;
    public Drawable q0;
    public boolean r;
    public int r0;
    public boolean s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final ArrayList v0;
    public boolean w;
    public final ey0 w0;
    public boolean x;
    public my0 x0;
    public boolean y;
    public AnimatorSet y0;
    public byte z0;

    public ry0(int i, k0c k0cVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = znc.t0;
        this.J = true;
        sc scVar = new sc();
        this.Y = scVar;
        this.Z = true;
        int i2 = p0c.b5;
        this.a0 = i2;
        this.b0 = true;
        this.c0 = true;
        this.f0 = bm.m;
        this.i0 = (short) 400;
        this.j0 = a73.h;
        this.m0 = (byte) 16;
        this.n0 = true;
        this.o0 = (byte) 51;
        this.p0 = true;
        this.t0 = true;
        this.u0 = true;
        this.v0 = new ArrayList();
        this.w0 = new ey0(this, (byte) 1);
        this.B0 = 0.0f;
        this.E0 = p0c.U6;
        this.J0 = true;
        this.K0 = new qo((int[]) null);
        this.R0 = true;
        this.S0 = (byte) 51;
        this.V0 = new x45();
        this.Z0 = -1;
        this.b1 = i2;
        this.e1 = -1L;
        this.H0 = k0cVar;
        if (i == 3) {
            bm.T(getWindow());
            this.h = false;
            this.n = false;
            this.r = false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            getWindow().addFlags(-2147483392);
            if (i != 1) {
                this.m0 = (byte) 48;
            }
        } else {
            getWindow().addFlags(-2147417856);
        }
        this.h0 = ViewConfiguration.get(context).getScaledTouchSlop();
        Rect rect = new Rect();
        qy0 qy0Var = new qy0(o40.e(context, 2131232759));
        this.q0 = qy0Var;
        int u0 = p0c.u0(i2, this.H0);
        this.a1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        qy0Var.setColorFilter(porterDuffColorFilter);
        this.q0.getPadding(rect);
        this.s0 = rect.left;
        this.r0 = rect.top;
        iy0 iy0Var = new iy0(this, getContext());
        this.c = iy0Var;
        iy0Var.setClipChildren(false);
        iy0Var.setClipToPadding(false);
        iy0Var.setBackground(scVar);
        this.l0 = z;
        if (i == 1) {
            iy0Var.setFitsSystemWindows(true);
            iy0Var.setOnApplyWindowInsetsListener(new ix0(this, (byte) 1));
        }
        if (i3 >= 30) {
            iy0Var.setSystemUiVisibility(1792);
        } else {
            iy0Var.setSystemUiVisibility(1280);
        }
        scVar.setAlpha(0);
        if (i == 3) {
            ao0 ao0Var = new ao0(this);
            WeakHashMap weakHashMap = cvc.a;
            uuc.i(iy0Var, ao0Var);
        }
    }

    public boolean A() {
        return this.b0;
    }

    public boolean B() {
        return this.c0;
    }

    public boolean D(MotionEvent motionEvent) {
        return false;
    }

    public void E() {
        e eVar = this.f1;
        if (eVar != null) {
            eVar.removeSheet(this);
            bm.F2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            zf4.g(e, false);
        }
    }

    public final void F() {
        H(p0c.U6);
    }

    public final void G(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.E0 = -1;
        this.Z0 = -1;
        this.F0 = i;
        u0(i);
    }

    public final void H(int i) {
        G(p0c.u0(i, this.H0));
        this.Z0 = i;
    }

    public final int I() {
        WindowInsets windowInsets;
        int i;
        int i2;
        int i3;
        if (this.g0 && (windowInsets = this.f) != null) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            if (!this.d && this.h && systemGestureInsets != null) {
                i = systemGestureInsets.left;
                if (i == 0) {
                    i3 = systemGestureInsets.right;
                    if (i3 == 0) {
                        return 0;
                    }
                }
                i2 = systemGestureInsets.bottom;
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public int J() {
        return (int) (this.R * 1.0f);
    }

    public int K() {
        return 0;
    }

    public int L() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int M() {
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            return (int) (windowInsets.getSystemWindowInsetLeft() * 1.0f);
        }
        return 0;
    }

    public final mxa O() {
        if (this.W0 == null) {
            x45 x45Var = new x45();
            iy0 iy0Var = this.c;
            x45Var.i(iy0Var);
            oh0 oh0Var = new oh0(x45Var, new ao0(this));
            this.X0 = oh0Var;
            oh0Var.k(iy0Var, null, this.H0);
            this.X0.p = new jc0(this, (byte) 2);
            mxa mxaVar = new mxa(getContext());
            this.W0 = mxaVar;
            iy0Var.addView(mxaVar, o6f.c(-1.0f, -1));
        }
        return this.W0;
    }

    public ArrayList P() {
        return null;
    }

    public final int Q(int i) {
        return p0c.u0(i, this.H0);
    }

    public boolean R(float f, float f2) {
        FrameLayout frameLayout = this.E;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.E.getChildAt(0);
            if (f2 >= childAt.getY() + this.E.getY()) {
                if (f2 <= childAt.getY() + this.E.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.E.getX()) {
                        if (f <= childAt.getX() + this.E.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (f2 >= this.b.getTop() && f >= this.b.getLeft() && f <= this.b.getRight()) {
            return false;
        }
        return true;
    }

    public final WindowInsets S(WindowInsets windowInsets) {
        m0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (!bm.S1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.f1 = eVar;
                sc scVar = this.Y;
                if (scVar != null) {
                    ((Paint) scVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                }
            }
        }
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void a(boolean z) {
        dismiss();
    }

    public void a0(float f) {
        iy0 iy0Var = this.c;
        if (iy0Var != null) {
            iy0Var.invalidate();
        }
    }

    public final void c0() {
        Window window;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        int i4;
        e eVar = this.f1;
        iy0 iy0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.f1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f1.getLayoutContainer().getWindowToken(), 2)) {
                    bm.h3(new ey0(this, (byte) 0), 80L);
                } else {
                    bm.F2(iy0Var);
                    this.f1.getLayoutContainer().addView(iy0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(iy0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.Z && p0c.v0(null, p0c.m8, true) == -1) {
            iy0Var.setSystemUiVisibility(iy0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            kd kdVar = new kd((byte) 5, getContext(), this);
            this.b = kdVar;
            kdVar.setBackgroundDrawable(this.q0);
            ViewGroup viewGroup = this.b;
            int i5 = this.s0;
            if (this.t0) {
                i3 = bm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.r0) - 1;
            int i7 = this.s0;
            if (this.u0) {
                i4 = bm.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        iy0Var.addView(this.b, 0, o6f.e(-1, -2, 80));
        if (this.E == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.E = frameLayout;
            iy0Var.addView(frameLayout, iy0Var.indexOfChild(this.b) + 1, o6f.e(-1, -2, 80));
        }
        if (this.O != null) {
            jy0 jy0Var = new jy0((byte) 0, getContext(), this);
            this.k0 = jy0Var;
            jy0Var.setText(this.O);
            boolean z = this.P;
            jy0 jy0Var2 = this.k0;
            if (z) {
                r1c.X(jy0Var2, p0c.d5, this.H0);
                this.k0.setTextSize(1, 20.0f);
                this.k0.setTypeface(bm.o());
                jy0 jy0Var3 = this.k0;
                int M = bm.M(21.0f);
                if (this.Q) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                jy0Var3.setPadding(M, bm.M(f3), bm.M(21.0f), bm.M(8.0f));
            } else {
                r1c.X(jy0Var2, p0c.k5, this.H0);
                this.k0.setTextSize(1, 16.0f);
                jy0 jy0Var4 = this.k0;
                int M2 = bm.M(16.0f);
                if (this.Q) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                jy0Var4.setPadding(M2, bm.M(f), bm.M(16.0f), bm.M(8.0f));
            }
            boolean z2 = this.Q;
            jy0 jy0Var5 = this.k0;
            if (z2) {
                jy0Var5.setSingleLine(false);
                this.k0.setMaxLines(5);
                this.k0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                jy0Var5.setLines(1);
                this.k0.setSingleLine(true);
                this.k0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.k0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            jy0 jy0Var6 = this.k0;
            if (this.Q) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(jy0Var6, o6f.c(f2, -1));
            this.k0.setOnTouchListener(new s8((byte) 18));
            i = 48;
        } else {
            i = 0;
        }
        ViewGroup viewGroup3 = this.N;
        if (viewGroup3 != null) {
            if (viewGroup3.getParent() != null) {
                ((ViewGroup) this.N.getParent()).removeView(this.N);
            }
            boolean z3 = this.R0;
            ViewGroup viewGroup4 = this.b;
            if (!z3) {
                viewGroup4.setClipToPadding(false);
                this.b.setClipChildren(false);
                iy0Var.setClipToPadding(false);
                iy0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.N, o6f.d(-1, -2.0f, this.S0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.N.getLayoutParams()).topMargin = bm.M(f4) + (-this.r0);
            } else {
                viewGroup4.addView(this.N, o6f.d(-1, -2.0f, this.S0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.L != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.L;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    ly0 ly0Var = new ly0(this.W, this.H0, getContext());
                    CharSequence charSequence = this.L[i8];
                    int[] iArr = this.M;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    ly0Var.a(charSequence, i2, null, this.P);
                    this.b.addView(ly0Var, o6f.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    ly0Var.setTag(Integer.valueOf(i8));
                    ly0Var.setOnClickListener(new lh(this, (byte) 1));
                    this.v0.add(ly0Var);
                }
                i8++;
            }
        }
        if (this.f1 == null && window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            int i9 = attributes.flags & (-3);
            attributes.flags = i9;
            if (this.l0) {
                attributes.softInputMode = this.m0;
            } else {
                i9 |= 131072;
                attributes.flags = i9;
            }
            if (this.V) {
                attributes.flags = i9 | (-2147416832);
                iy0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            bm.m(attributes);
            window.setAttributes(attributes);
        }
    }

    @Override
    public final View d() {
        return this.c;
    }

    public boolean d0(View view) {
        return false;
    }

    @Override
    public void dismiss() {
        long j;
        my0 my0Var = this.x0;
        if ((my0Var != null && !my0Var.b()) || this.I) {
            return;
        }
        this.I = true;
        mxa mxaVar = this.W0;
        if (mxaVar != null) {
            mxaVar.a(false);
        }
        DialogInterface.OnDismissListener onDismissListener = this.G0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        AnimatorSet animatorSet = this.y0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y0 = null;
        }
        this.z0 = (byte) 0;
        g0();
        if (this.M0) {
            bm.g3(new ey0(this, (byte) 2));
            j = 0;
        } else {
            bm.x1(this.c);
            this.z0 = (byte) 2;
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new fy0(this, (byte) 2));
            this.y0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.T0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, bm.M(48.0f));
                    ofFloat2.addUpdateListener(new fy0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(bm.n, J())) + bm.M(10.0f) + L() + this.e);
                    ofFloat3.addUpdateListener(new fy0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.Y, to.d, 0));
            arrayList.add(this.A0);
            z(arrayList, false);
            this.y0.playTogether(arrayList);
            boolean z = this.T0;
            AnimatorSet animatorSet2 = this.y0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.y0.setInterpolator(a73.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.y0.setInterpolator(a73.g);
            }
            this.y0.addListener(new ky0(this, (byte) 1));
            xw7.e().k(xw7.l1, 512);
            this.y0.start();
        }
        b41 b41Var = b41.x;
        if (b41Var != null && b41Var.m && b41Var.s) {
            if (j > 0) {
                b41Var.c(((float) j) * 0.6f, pk7.e1().getBoolean("view_animations", true));
            } else {
                b41Var.b();
            }
        }
        v0(false);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.I) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int e(int i) {
        float f;
        ViewGroup viewGroup;
        if (w() && (viewGroup = this.b) != null) {
            if (this.T0) {
                f = viewGroup.getAlpha();
            } else {
                int M = bm.M(10.0f) + L() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(bm.n, J()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return fp2.f(f, i, this.F0);
    }

    public boolean e0(View view) {
        return false;
    }

    @Override
    public boolean f() {
        return this.Z;
    }

    public boolean f0() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    public j41 j() {
        return new j41(this.E, this.H0);
    }

    public void j0(float f) {
        iy0 iy0Var = this.c;
        if (iy0Var != null) {
            iy0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof h0c) && !this.U0) {
            this.U0 = true;
            try {
                try {
                    ((h0c) this).updateColors();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } finally {
                this.U0 = false;
            }
        }
    }

    public final void m0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || bm.E) && this.f0 != systemWindowInsetTop) {
            this.f0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
    }

    public void n(Runnable runnable) {
        this.G0 = new pe(runnable, (byte) 1);
    }

    public void n0(boolean z) {
        this.p0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            b0();
        }
    }

    @Override
    public void onBackPressed() {
        mxa mxaVar = this.W0;
        if (mxaVar != null && mxaVar.I) {
            mxaVar.a(true);
        } else if (this.f1 == null) {
            super.onBackPressed();
        } else {
            dismiss();
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c0();
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public final void p() {
        onBackPressed();
    }

    public final void p0(int i) {
        this.q0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.a1 != i) {
            this.a1 = i;
            iy0 iy0Var = this.c;
            if (iy0Var != null) {
                iy0Var.invalidate(0, iy0Var.getMeasuredHeight() - iy0Var.x, iy0Var.getMeasuredWidth(), iy0Var.getMeasuredHeight());
            }
        }
    }

    public final void q0(int i) {
        p0(p0c.u0(i, this.H0));
        Drawable drawable = this.q0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.a1, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.b1 = i;
    }

    public final void r0(boolean z) {
        this.g0 = z;
        this.h = z;
    }

    @Override
    public final boolean s() {
        return !this.I;
    }

    public final void s0(boolean z) {
        if (this.l0 == z) {
            return;
        }
        this.l0 = z;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.l0) {
            attributes.softInputMode = this.m0;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        this.O = charSequence;
        this.P = false;
    }

    @Override
    public void show() {
        long j;
        if (!bm.O1(getContext())) {
            return;
        }
        if (this.f1 != null) {
            c0();
        } else {
            super.show();
        }
        v0(true);
        if (this.l0) {
            getWindow().setSoftInputMode(this.m0);
        }
        int i = 0;
        this.I = false;
        AnimatorSet animatorSet = this.y0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y0 = null;
        }
        this.z0 = (byte) 0;
        ViewGroup viewGroup = this.b;
        Point point = bm.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.s0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.d0;
        sc scVar = this.Y;
        if (z) {
            if (this.n0) {
                i = this.o0;
            }
            scVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        scVar.setAlpha(0);
        this.H = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (bm.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(bm.n, J()));
        }
        viewGroup2.setTranslationY(measuredHeight + i);
        b0();
        if (this.Q0) {
            j = 0;
        } else {
            j = 150;
        }
        if (this.y) {
            j = 500;
        }
        p1 p1Var = new p1(this, (byte) 10);
        this.G = p1Var;
        bm.h3(p1Var, j);
    }

    @Override
    public boolean t(Dialog dialog) {
        return false;
    }

    public final void t0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.v0;
            if (i < arrayList.size()) {
                ly0 ly0Var = (ly0) arrayList.get(i);
                ly0Var.a.setTextColor(i2);
                ly0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public void u0(int i) {
        this.d1 = i;
        iy0 iy0Var = this.c;
        if (iy0Var != null) {
            iy0Var.invalidate();
        }
        boolean z = false;
        if (this.f1 != null) {
            LaunchActivity.L1.I(true, true, true);
            if (bm.B(e(p0c.u0(p0c.U6, this.H0))) >= 0.721f) {
                z = true;
            }
            bm.n3(iy0Var, z);
            return;
        }
        bm.s3(this, this.d1, true, null);
        if (bm.B(this.d1) > 0.721d) {
            z = true;
        }
        bm.m3(this, z);
    }

    public final void v0(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            if (this.L0 > 0) {
                if (z) {
                    xw7.e().k(xw7.l1, Integer.valueOf(this.L0));
                } else {
                    xw7.e().k(xw7.m1, Integer.valueOf(this.L0));
                }
            }
        }
    }

    @Override
    public final boolean w() {
        iy0 iy0Var = this.c;
        if (iy0Var != null && iy0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void w0(boolean z) {
        int i;
        this.Z = z;
        int v0 = p0c.v0(null, p0c.m8, true);
        iy0 iy0Var = this.c;
        int systemUiVisibility = iy0Var.getSystemUiVisibility();
        if (this.Z && v0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        iy0Var.setSystemUiVisibility(i);
        if (this.f1 != null) {
            LaunchActivity.L1.I(true, true, true);
        }
    }

    public final void x0(View view, g16 g16Var, boolean z) {
        if ((g16Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            mxa O = O();
            if (O.I) {
                return;
            }
            pxa pxaVar = this.Y0;
            if (pxaVar == null) {
                pxaVar = new pxa(O, this.X0, this.H0);
                this.Y0 = pxaVar;
            }
            pxa pxaVar2 = pxaVar;
            if (!pxaVar.f) {
                pxaVar.e = view;
            }
            if (!pxaVar2.f) {
                pxaVar2.n = z;
            }
            g16Var.p = new gy0(O, (byte) 0);
            O.f(pxaVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) g16Var.H);
            return;
        }
        g16Var.c0();
    }

    public final void y0() {
        int u0;
        boolean z;
        Drawable drawable;
        int u02;
        int i = this.b1;
        iy0 iy0Var = this.c;
        if (i >= 0 && (drawable = this.q0) != null && this.c1 != null && drawable.getColorFilter() == this.c1 && (u02 = p0c.u0(this.b1, this.H0)) != this.a1) {
            Drawable drawable2 = this.q0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.c1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.a1 = u02;
            if (iy0Var != null) {
                iy0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.Z0;
        if (i2 >= 0 && this.E0 < 0 && this.d1 == this.F0 && (u0 = p0c.u0(i2, this.H0)) != this.F0) {
            this.F0 = u0;
            this.d1 = u0;
            if (iy0Var != null) {
                iy0Var.invalidate();
            }
            if (bm.B(u0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.f1 != null) {
                bm.n3(iy0Var, z);
                return;
            }
            bm.s3(this, u0, false, null);
            bm.m3(this, z);
        }
    }

    public void X() {
    }

    public void Y() {
    }

    public void b0() {
    }

    public void g0() {
    }

    public void h0() {
    }

    public void i0() {
    }

    public void k0() {
    }

    public void T(Canvas canvas) {
    }

    public bhd V(bhd bhdVar) {
        return bhdVar;
    }

    public void W(Configuration configuration) {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void g(int i) {
    }

    public void x(HashSet hashSet) {
    }

    public void z(ArrayList arrayList, boolean z) {
    }

    public ry0(Context context, boolean z) {
        this(1, (k0c) null, context, z);
    }

    public ry0(k0c k0cVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, k0cVar, context, z);
    }
}
