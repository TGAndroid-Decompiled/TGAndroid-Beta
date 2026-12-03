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
import android.graphics.drawable.DrawableWrapper;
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
public class ly0 extends Dialog implements yg0 {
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
    public stb H0;
    public boolean I;
    public boolean I0;
    public final boolean J;
    public boolean J0;
    public DialogInterface.OnClickListener K;
    public final co K0;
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
    public final f25 V0;
    public byte W;
    public kra W0;
    public Integer X;
    public dh0 X0;
    public final pc Y;
    public e07 Y0;
    public boolean Z;
    public int Z0;
    public int a;
    public int a0;
    public int a1;
    public ViewGroup b;
    public boolean b0;
    public int b1;
    public final cy0 c;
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
    public final k63 j0;
    public dy0 k0;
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
    public final yx0 w0;
    public boolean x;
    public gy0 x0;
    public boolean y;
    public AnimatorSet y0;
    public byte z0;

    public ly0(int i, stb stbVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = ygc.t0;
        this.J = true;
        pc pcVar = new pc();
        this.Y = pcVar;
        this.Z = true;
        int i2 = wtb.h5;
        this.a0 = i2;
        this.b0 = true;
        this.c0 = true;
        this.f0 = pl.m;
        this.i0 = (short) 400;
        this.j0 = k63.h;
        this.m0 = (byte) 16;
        this.n0 = true;
        this.o0 = (byte) 51;
        this.p0 = true;
        this.t0 = true;
        this.u0 = true;
        this.v0 = new ArrayList();
        this.w0 = new yx0(this, (byte) 1);
        this.B0 = 0.0f;
        this.E0 = wtb.a7;
        this.J0 = true;
        this.K0 = new co((int[]) null);
        this.R0 = true;
        this.S0 = (byte) 51;
        this.V0 = new f25();
        this.Z0 = -1;
        this.b1 = i2;
        this.e1 = -1L;
        this.H0 = stbVar;
        if (i == 3) {
            pl.T(getWindow());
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
        DrawableWrapper drawableWrapper = new DrawableWrapper(a10.e(context, 2131232748));
        this.q0 = drawableWrapper;
        int v0 = wtb.v0(i2, this.H0);
        this.a1 = v0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawableWrapper.setColorFilter(porterDuffColorFilter);
        this.q0.getPadding(rect);
        this.s0 = rect.left;
        this.r0 = rect.top;
        cy0 cy0Var = new cy0(this, getContext());
        this.c = cy0Var;
        cy0Var.setClipChildren(false);
        cy0Var.setClipToPadding(false);
        cy0Var.setBackground(pcVar);
        this.l0 = z;
        if (i == 1) {
            cy0Var.setFitsSystemWindows(true);
            cy0Var.setOnApplyWindowInsetsListener(new cx0(this, (byte) 1));
        }
        if (i3 >= 30) {
            cy0Var.setSystemUiVisibility(1792);
        } else {
            cy0Var.setSystemUiVisibility(1280);
        }
        pcVar.setAlpha(0);
        if (i == 3) {
            rn0 rn0Var = new rn0(this);
            WeakHashMap weakHashMap = knc.a;
            cnc.i(cy0Var, rn0Var);
        }
    }

    public boolean A() {
        return this.c0;
    }

    public boolean C(MotionEvent motionEvent) {
        return false;
    }

    public void E() {
        e eVar = this.f1;
        if (eVar != null) {
            eVar.removeSheet(this);
            pl.D2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ve4.g(e, false);
        }
    }

    public final void F() {
        I(wtb.a7);
    }

    public final void H(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.E0 = -1;
        this.Z0 = -1;
        this.F0 = i;
        t0(i);
    }

    public final void I(int i) {
        H(wtb.v0(i, this.H0));
        this.Z0 = i;
    }

    public final int J() {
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

    public int K() {
        return (int) (this.R * 1.0f);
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

    public final kra N() {
        if (this.W0 == null) {
            f25 f25Var = new f25();
            cy0 cy0Var = this.c;
            f25Var.i(cy0Var);
            dh0 dh0Var = new dh0(f25Var, new rn0(this));
            this.X0 = dh0Var;
            dh0Var.k(cy0Var, null, this.H0);
            this.X0.o = new ks0(this, (byte) 1);
            kra kraVar = new kra(getContext());
            this.W0 = kraVar;
            cy0Var.addView(kraVar, sye.c(-1.0f, -1));
        }
        return this.W0;
    }

    public ArrayList P() {
        return null;
    }

    public final int Q(int i) {
        return wtb.v0(i, this.H0);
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
        if (!pl.Q1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.f1 = eVar;
                pc pcVar = this.Y;
                if (pcVar != null) {
                    ((Paint) pcVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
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
        cy0 cy0Var = this.c;
        if (cy0Var != null) {
            cy0Var.invalidate();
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
        cy0 cy0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.f1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f1.getLayoutContainer().getWindowToken(), 2)) {
                    pl.f3(new yx0(this, (byte) 0), 80L);
                } else {
                    pl.D2(cy0Var);
                    this.f1.getLayoutContainer().addView(cy0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(cy0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.Z && wtb.w0(null, wtb.s8, true) == -1) {
            cy0Var.setSystemUiVisibility(cy0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            hd hdVar = new hd((byte) 5, getContext(), this);
            this.b = hdVar;
            hdVar.setBackgroundDrawable(this.q0);
            ViewGroup viewGroup = this.b;
            int i5 = this.s0;
            if (this.t0) {
                i3 = pl.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.r0) - 1;
            int i7 = this.s0;
            if (this.u0) {
                i4 = pl.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        cy0Var.addView(this.b, 0, sye.e(-1, -2, 80));
        if (this.E == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.E = frameLayout;
            cy0Var.addView(frameLayout, cy0Var.indexOfChild(this.b) + 1, sye.e(-1, -2, 80));
        }
        if (this.O != null) {
            dy0 dy0Var = new dy0((byte) 0, getContext(), this);
            this.k0 = dy0Var;
            dy0Var.setText(this.O);
            boolean z = this.P;
            dy0 dy0Var2 = this.k0;
            if (z) {
                uub.X(dy0Var2, wtb.j5, this.H0);
                this.k0.setTextSize(1, 20.0f);
                this.k0.setTypeface(pl.o());
                dy0 dy0Var3 = this.k0;
                int M = pl.M(21.0f);
                if (this.Q) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                dy0Var3.setPadding(M, pl.M(f3), pl.M(21.0f), pl.M(8.0f));
            } else {
                uub.X(dy0Var2, wtb.q5, this.H0);
                this.k0.setTextSize(1, 16.0f);
                dy0 dy0Var4 = this.k0;
                int M2 = pl.M(16.0f);
                if (this.Q) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                dy0Var4.setPadding(M2, pl.M(f), pl.M(16.0f), pl.M(8.0f));
            }
            boolean z2 = this.Q;
            dy0 dy0Var5 = this.k0;
            if (z2) {
                dy0Var5.setSingleLine(false);
                this.k0.setMaxLines(5);
                this.k0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                dy0Var5.setLines(1);
                this.k0.setSingleLine(true);
                this.k0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.k0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            dy0 dy0Var6 = this.k0;
            if (this.Q) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(dy0Var6, sye.c(f2, -1));
            this.k0.setOnTouchListener(new p8((byte) 19));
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
                cy0Var.setClipToPadding(false);
                cy0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.N, sye.d(-1, -2.0f, this.S0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.N.getLayoutParams()).topMargin = pl.M(f4) + (-this.r0);
            } else {
                viewGroup4.addView(this.N, sye.d(-1, -2.0f, this.S0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.L != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.L;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    fy0 fy0Var = new fy0(this.W, this.H0, getContext());
                    CharSequence charSequence = this.L[i8];
                    int[] iArr = this.M;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    fy0Var.a(charSequence, i2, null, this.P);
                    this.b.addView(fy0Var, sye.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    fy0Var.setTag(Integer.valueOf(i8));
                    fy0Var.setOnClickListener(new zg(this, (byte) 1));
                    this.v0.add(fy0Var);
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
                cy0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            pl.m(attributes);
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
        gy0 gy0Var = this.x0;
        if ((gy0Var != null && !gy0Var.b()) || this.I) {
            return;
        }
        this.I = true;
        kra kraVar = this.W0;
        if (kraVar != null) {
            kraVar.a(false);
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
            pl.e3(new yx0(this, (byte) 2));
            j = 0;
        } else {
            pl.v1(this.c);
            this.z0 = (byte) 2;
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new zx0(this, (byte) 2));
            this.y0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.T0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, pl.M(48.0f));
                    ofFloat2.addUpdateListener(new zx0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(pl.n, K())) + pl.M(10.0f) + L() + this.e);
                    ofFloat3.addUpdateListener(new zx0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.Y, go.d, 0));
            arrayList.add(this.A0);
            y(arrayList, false);
            this.y0.playTogether(arrayList);
            boolean z = this.T0;
            AnimatorSet animatorSet2 = this.y0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.y0.setInterpolator(k63.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.y0.setInterpolator(k63.g);
            }
            this.y0.addListener(new ey0(this, (byte) 1));
            es7.e().k(es7.j1, 512);
            this.y0.start();
        }
        u31 u31Var = u31.x;
        if (u31Var != null && u31Var.m && u31Var.s) {
            if (j > 0) {
                u31Var.c(((float) j) * 0.6f, ah7.e1().getBoolean("view_animations", true));
            } else {
                u31Var.b();
            }
        }
        u0(false);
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
                int M = pl.M(10.0f) + L() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(pl.n, K()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return mo2.f(f, i, this.F0);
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

    public c41 j() {
        return new c41(this.E, this.H0);
    }

    public void j0(float f) {
        cy0 cy0Var = this.c;
        if (cy0Var != null) {
            cy0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof ptb) && !this.U0) {
            this.U0 = true;
            try {
                try {
                    ((ptb) this).updateColors();
                } catch (Exception e) {
                    ve4.g(e, true);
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
        if ((systemWindowInsetTop != 0 || pl.E) && this.f0 != systemWindowInsetTop) {
            this.f0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
    }

    @Override
    public void n(Runnable runnable) {
        this.G0 = new ce(runnable, (byte) 1);
    }

    public void n0(boolean z) {
        this.p0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            b0();
        }
    }

    public final void o0(int i) {
        this.q0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.a1 != i) {
            this.a1 = i;
            cy0 cy0Var = this.c;
            if (cy0Var != null) {
                cy0Var.invalidate(0, cy0Var.getMeasuredHeight() - cy0Var.x, cy0Var.getMeasuredWidth(), cy0Var.getMeasuredHeight());
            }
        }
    }

    @Override
    public void onBackPressed() {
        kra kraVar = this.W0;
        if (kraVar != null && kraVar.I) {
            kraVar.a(true);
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
        o0(wtb.v0(i, this.H0));
        Drawable drawable = this.q0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.a1, PorterDuff.Mode.MULTIPLY);
        this.c1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.b1 = i;
    }

    public final void q0(boolean z) {
        this.g0 = z;
        this.h = z;
    }

    public final void r0(boolean z) {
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
    public final boolean s() {
        return !this.I;
    }

    public final void s0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.v0;
            if (i < arrayList.size()) {
                fy0 fy0Var = (fy0) arrayList.get(i);
                fy0Var.a.setTextColor(i2);
                fy0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        this.O = charSequence;
        this.P = false;
    }

    @Override
    public void show() {
        long j;
        if (!pl.M1(getContext())) {
            return;
        }
        if (this.f1 != null) {
            c0();
        } else {
            super.show();
        }
        u0(true);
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
        Point point = pl.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.s0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.d0;
        pc pcVar = this.Y;
        if (z) {
            if (this.n0) {
                i = this.o0;
            }
            pcVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        pcVar.setAlpha(0);
        this.H = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (pl.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(pl.n, K()));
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
        pl.f3(p1Var, j);
    }

    @Override
    public boolean t(Dialog dialog) {
        return false;
    }

    public void t0(int i) {
        this.d1 = i;
        cy0 cy0Var = this.c;
        if (cy0Var != null) {
            cy0Var.invalidate();
        }
        boolean z = false;
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
            if (pl.B(e(wtb.v0(wtb.a7, this.H0))) >= 0.721f) {
                z = true;
            }
            pl.l3(cy0Var, z);
            return;
        }
        pl.q3(this, this.d1, true, null);
        if (pl.B(this.d1) > 0.721d) {
            z = true;
        }
        pl.k3(this, z);
    }

    public final void u0(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            if (this.L0 > 0) {
                if (z) {
                    es7.e().k(es7.j1, Integer.valueOf(this.L0));
                } else {
                    es7.e().k(es7.k1, Integer.valueOf(this.L0));
                }
            }
        }
    }

    public final void v0(boolean z) {
        int i;
        this.Z = z;
        int w0 = wtb.w0(null, wtb.s8, true);
        cy0 cy0Var = this.c;
        int systemUiVisibility = cy0Var.getSystemUiVisibility();
        if (this.Z && w0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        cy0Var.setSystemUiVisibility(i);
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
        }
    }

    @Override
    public final boolean w() {
        cy0 cy0Var = this.c;
        if (cy0Var != null && cy0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void w0(View view, dy5 dy5Var, boolean z) {
        if ((dy5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            kra N = N();
            if (N.I) {
                return;
            }
            e07 e07Var = this.Y0;
            if (e07Var == null) {
                e07Var = new e07(N, this.X0, this.H0);
                this.Y0 = e07Var;
            }
            if (!e07Var.c) {
                e07Var.r = view;
                e07Var.d = z;
            }
            dy5Var.p = new ay0(N, (byte) 0);
            N.f(e07Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) dy5Var.F);
            return;
        }
        dy5Var.c0();
    }

    public final void x0() {
        int v0;
        boolean z;
        Drawable drawable;
        int v02;
        int i = this.b1;
        cy0 cy0Var = this.c;
        if (i >= 0 && (drawable = this.q0) != null && this.c1 != null && drawable.getColorFilter() == this.c1 && (v02 = wtb.v0(this.b1, this.H0)) != this.a1) {
            Drawable drawable2 = this.q0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            this.c1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.a1 = v02;
            if (cy0Var != null) {
                cy0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.Z0;
        if (i2 >= 0 && this.E0 < 0 && this.d1 == this.F0 && (v0 = wtb.v0(i2, this.H0)) != this.F0) {
            this.F0 = v0;
            this.d1 = v0;
            if (cy0Var != null) {
                cy0Var.invalidate();
            }
            if (pl.B(v0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.f1 != null) {
                pl.l3(cy0Var, z);
                return;
            }
            pl.q3(this, v0, false, null);
            pl.k3(this, z);
        }
    }

    public boolean z() {
        return this.b0;
    }

    public void T(Canvas canvas) {
    }

    public d9d V(d9d d9dVar) {
        return d9dVar;
    }

    public void W(Configuration configuration) {
    }

    public void X() {
    }

    public void Y() {
    }

    @Override
    public final void b(boolean z) {
    }

    public void b0() {
    }

    @Override
    public final void g(int i) {
    }

    public void g0() {
    }

    public void h0() {
    }

    public void i0() {
    }

    public void k0() {
    }

    public void x(HashSet hashSet) {
    }

    public void y(ArrayList arrayList, boolean z) {
    }

    public ly0(Context context, boolean z) {
        this(1, (stb) null, context, z);
    }

    public ly0(stb stbVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, stbVar, context, z);
    }
}
