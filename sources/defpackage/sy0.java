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
public class sy0 extends Dialog implements th0 {
    public static final int j1 = 0;
    public ny0 A0;
    public AnimatorSet B0;
    public byte C0;
    public ValueAnimator D0;
    public float E0;
    public boolean F0;
    public float G0;
    public FrameLayout H;
    public int H0;
    public boolean I;
    public int I0;
    public o1 J;
    public DialogInterface.OnDismissListener J0;
    public int K;
    public wue K0;
    public boolean L;
    public boolean L0;
    public final boolean M;
    public boolean M0;
    public DialogInterface.OnClickListener N;
    public final ep N0;
    public CharSequence[] O;
    public byte O0;
    public int[] P;
    public boolean P0;
    public ViewGroup Q;
    public ValueAnimator Q0;
    public CharSequence R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public boolean T;
    public boolean T0;
    public int U;
    public boolean U0;
    public int V;
    public byte V0;
    public int W;
    public boolean W0;
    public boolean X;
    public boolean X0;
    public boolean Y;
    public final j35 Y0;
    public byte Z;
    public yoa Z0;
    public int a;
    public Integer a0;
    public xh0 a1;
    public ViewGroup b;
    public final sd b0;
    public bpa b1;
    public final jy0 c;
    public boolean c0;
    public int c1;
    public boolean d;
    public int d0;
    public int d1;
    public int e;
    public boolean e0;
    public int e1;
    public WindowInsets f;
    public boolean f0;
    public PorterDuffColorFilter f1;
    public boolean g0;
    public int g1;
    public boolean h;
    public boolean h0;
    public long h1;
    public int i0;
    public e i1;
    public boolean j0;
    public final int k0;
    public final short l0;
    public final t43 m0;
    public boolean n;
    public ky0 n0;
    public boolean o0;
    public final byte p0;
    public boolean q0;
    public boolean r;
    public byte r0;
    public boolean s;
    public boolean s0;
    public Drawable t0;
    public int u0;
    public int v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public final fy0 z0;

    public sy0(int i, wue wueVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = zhf.w0;
        this.M = true;
        sd sdVar = new sd();
        this.b0 = sdVar;
        this.c0 = true;
        int i2 = ave.b5;
        this.d0 = i2;
        this.e0 = true;
        this.f0 = true;
        this.i0 = pm.m;
        this.l0 = (short) 400;
        this.m0 = t43.h;
        this.p0 = (byte) 16;
        this.q0 = true;
        this.r0 = (byte) 51;
        this.s0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = new ArrayList();
        this.z0 = new fy0(this, (byte) 1);
        this.E0 = 0.0f;
        this.H0 = ave.U6;
        this.M0 = true;
        this.N0 = new ep((int[]) null);
        this.U0 = true;
        this.V0 = (byte) 51;
        this.Y0 = new j35();
        this.c1 = -1;
        this.e1 = i2;
        this.h1 = -1L;
        this.K0 = wueVar;
        if (i == 3) {
            pm.T(getWindow());
            this.h = false;
            this.n = false;
            this.r = false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            getWindow().addFlags(-2147483392);
            if (i != 1) {
                this.p0 = (byte) 48;
            }
        } else {
            getWindow().addFlags(-2147417856);
        }
        this.k0 = ViewConfiguration.get(context).getScaledTouchSlop();
        Rect rect = new Rect();
        ry0 ry0Var = new ry0(c50.e(context, 2131232760));
        this.t0 = ry0Var;
        int u0 = ave.u0(i2, this.K0);
        this.d1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        ry0Var.setColorFilter(porterDuffColorFilter);
        this.t0.getPadding(rect);
        this.v0 = rect.left;
        this.u0 = rect.top;
        jy0 jy0Var = new jy0(this, getContext());
        this.c = jy0Var;
        jy0Var.setClipChildren(false);
        jy0Var.setClipToPadding(false);
        jy0Var.setBackground(sdVar);
        this.o0 = z;
        if (i == 1) {
            jy0Var.setFitsSystemWindows(true);
            jy0Var.setOnApplyWindowInsetsListener(new jx0(this, (byte) 1));
        }
        if (i3 >= 30) {
            jy0Var.setSystemUiVisibility(1792);
        } else {
            jy0Var.setSystemUiVisibility(1280);
        }
        sdVar.setAlpha(0);
        if (i == 3) {
            mo0 mo0Var = new mo0(this);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(jy0Var, mo0Var);
        }
    }

    public boolean A() {
        return this.f0;
    }

    public boolean B(MotionEvent motionEvent) {
        return false;
    }

    public void C() {
        e eVar = this.i1;
        if (eVar != null) {
            eVar.removeSheet(this);
            pm.F2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            qe4.g(e, false);
        }
    }

    public final void D() {
        F(ave.U6);
    }

    public final void E(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.H0 = -1;
        this.c1 = -1;
        this.I0 = i;
        t0(i);
    }

    public final void F(int i) {
        E(ave.u0(i, this.K0));
        this.c1 = i;
    }

    public final int H() {
        WindowInsets windowInsets;
        int i;
        int i2;
        int i3;
        if (this.j0 && (windowInsets = this.f) != null) {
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

    public int I() {
        return (int) (this.U * 1.0f);
    }

    public int J() {
        return 0;
    }

    public int K() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int L() {
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            return (int) (windowInsets.getSystemWindowInsetLeft() * 1.0f);
        }
        return 0;
    }

    public final yoa M() {
        if (this.Z0 == null) {
            j35 j35Var = new j35();
            jy0 jy0Var = this.c;
            j35Var.i(jy0Var);
            xh0 xh0Var = new xh0(j35Var, new mo0(this));
            this.a1 = xh0Var;
            xh0Var.k(jy0Var, null, this.K0);
            this.a1.p = new xc0(this, (byte) 2);
            yoa yoaVar = new yoa(getContext());
            this.Z0 = yoaVar;
            jy0Var.addView(yoaVar, g2i.c(-1.0f, -1));
        }
        return this.Z0;
    }

    public ArrayList N() {
        return null;
    }

    public final int O(int i) {
        return ave.u0(i, this.K0);
    }

    public boolean P(float f, float f2) {
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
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

    public final WindowInsets R(WindowInsets windowInsets) {
        m0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (!pm.S1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.i1 = eVar;
                sd sdVar = this.b0;
                if (sdVar != null) {
                    ((Paint) sdVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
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
        jy0 jy0Var = this.c;
        if (jy0Var != null) {
            jy0Var.invalidate();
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
        e eVar = this.i1;
        jy0 jy0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.i1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.i1.getLayoutContainer().getWindowToken(), 2)) {
                    pm.i3(new fy0(this, (byte) 0), 80L);
                } else {
                    pm.F2(jy0Var);
                    this.i1.getLayoutContainer().addView(jy0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(jy0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.c0 && ave.v0(null, ave.m8, true) == -1) {
            jy0Var.setSystemUiVisibility(jy0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            ke keVar = new ke((byte) 6, getContext(), this);
            this.b = keVar;
            keVar.setBackgroundDrawable(this.t0);
            ViewGroup viewGroup = this.b;
            int i5 = this.v0;
            if (this.w0) {
                i3 = pm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.u0) - 1;
            int i7 = this.v0;
            if (this.x0) {
                i4 = pm.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        jy0Var.addView(this.b, 0, g2i.e(-1, -2, 80));
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.H = frameLayout;
            jy0Var.addView(frameLayout, jy0Var.indexOfChild(this.b) + 1, g2i.e(-1, -2, 80));
        }
        if (this.R != null) {
            ky0 ky0Var = new ky0((byte) 0, getContext(), this);
            this.n0 = ky0Var;
            ky0Var.setText(this.R);
            boolean z = this.S;
            ky0 ky0Var2 = this.n0;
            if (z) {
                bwe.X(ky0Var2, ave.d5, this.K0);
                this.n0.setTextSize(1, 20.0f);
                this.n0.setTypeface(pm.o());
                ky0 ky0Var3 = this.n0;
                int M = pm.M(21.0f);
                if (this.T) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                ky0Var3.setPadding(M, pm.M(f3), pm.M(21.0f), pm.M(8.0f));
            } else {
                bwe.X(ky0Var2, ave.k5, this.K0);
                this.n0.setTextSize(1, 16.0f);
                ky0 ky0Var4 = this.n0;
                int M2 = pm.M(16.0f);
                if (this.T) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                ky0Var4.setPadding(M2, pm.M(f), pm.M(16.0f), pm.M(8.0f));
            }
            boolean z2 = this.T;
            ky0 ky0Var5 = this.n0;
            if (z2) {
                ky0Var5.setSingleLine(false);
                this.n0.setMaxLines(5);
                this.n0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                ky0Var5.setLines(1);
                this.n0.setSingleLine(true);
                this.n0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.n0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            ky0 ky0Var6 = this.n0;
            if (this.T) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(ky0Var6, g2i.c(f2, -1));
            this.n0.setOnTouchListener(new s8((byte) 18));
            i = 48;
        } else {
            i = 0;
        }
        ViewGroup viewGroup3 = this.Q;
        if (viewGroup3 != null) {
            if (viewGroup3.getParent() != null) {
                ((ViewGroup) this.Q.getParent()).removeView(this.Q);
            }
            boolean z3 = this.U0;
            ViewGroup viewGroup4 = this.b;
            if (!z3) {
                viewGroup4.setClipToPadding(false);
                this.b.setClipChildren(false);
                jy0Var.setClipToPadding(false);
                jy0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.Q, g2i.d(-1, -2.0f, this.V0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).topMargin = pm.M(f4) + (-this.u0);
            } else {
                viewGroup4.addView(this.Q, g2i.d(-1, -2.0f, this.V0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.O != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.O;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    my0 my0Var = new my0(this.Z, this.K0, getContext());
                    CharSequence charSequence = this.O[i8];
                    int[] iArr = this.P;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    my0Var.a(charSequence, i2, null, this.S);
                    this.b.addView(my0Var, g2i.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    my0Var.setTag(Integer.valueOf(i8));
                    my0Var.setOnClickListener(new mi(this, (byte) 1));
                    this.y0.add(my0Var);
                }
                i8++;
            }
        }
        if (this.i1 == null && window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            int i9 = attributes.flags & (-3);
            attributes.flags = i9;
            if (this.o0) {
                attributes.softInputMode = this.p0;
            } else {
                i9 |= 131072;
                attributes.flags = i9;
            }
            if (this.Y) {
                attributes.flags = i9 | (-2147416832);
                jy0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            pm.m(attributes);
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
        ny0 ny0Var = this.A0;
        if ((ny0Var != null && !ny0Var.b()) || this.L) {
            return;
        }
        this.L = true;
        yoa yoaVar = this.Z0;
        if (yoaVar != null) {
            yoaVar.a(false);
        }
        DialogInterface.OnDismissListener onDismissListener = this.J0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        AnimatorSet animatorSet = this.B0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B0 = null;
        }
        this.C0 = (byte) 0;
        g0();
        if (this.P0) {
            pm.h3(new fy0(this, (byte) 2));
            j = 0;
        } else {
            pm.x1(this.c);
            this.C0 = (byte) 2;
            ValueAnimator valueAnimator = this.D0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.D0 = ofFloat;
            ofFloat.addUpdateListener(new gy0(this, (byte) 2));
            this.B0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.W0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, pm.M(48.0f));
                    ofFloat2.addUpdateListener(new gy0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(pm.n, I())) + pm.M(10.0f) + K() + this.e);
                    ofFloat3.addUpdateListener(new gy0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.b0, hp.d, 0));
            arrayList.add(this.D0);
            y(arrayList, false);
            this.B0.playTogether(arrayList);
            boolean z = this.W0;
            AnimatorSet animatorSet2 = this.B0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.B0.setInterpolator(t43.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.B0.setInterpolator(t43.g);
            }
            this.B0.addListener(new ly0(this, (byte) 1));
            ws7.e().k(ws7.l1, 512);
            this.B0.start();
        }
        c41 c41Var = c41.x;
        if (c41Var != null && c41Var.m && c41Var.s) {
            if (j > 0) {
                c41Var.c(((float) j) * 0.6f, gg7.g1().getBoolean("view_animations", true));
            } else {
                c41Var.b();
            }
        }
        u0(false);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.L) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int e(int i) {
        float f;
        ViewGroup viewGroup;
        if (w() && (viewGroup = this.b) != null) {
            if (this.W0) {
                f = viewGroup.getAlpha();
            } else {
                int M = pm.M(10.0f) + K() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(pm.n, I()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return en2.f(f, i, this.I0);
    }

    public boolean e0(View view) {
        return false;
    }

    @Override
    public boolean f() {
        return this.c0;
    }

    public boolean f0() {
        return false;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public j41 j() {
        return new j41(this.H, this.K0);
    }

    public void j0(float f) {
        jy0 jy0Var = this.c;
        if (jy0Var != null) {
            jy0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof tue) && !this.X0) {
            this.X0 = true;
            try {
                try {
                    ((tue) this).updateColors();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } finally {
                this.X0 = false;
            }
        }
    }

    public final void m0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || pm.E) && this.i0 != systemWindowInsetTop) {
            this.i0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
    }

    public void n(Runnable runnable) {
        this.J0 = new fg(runnable, (byte) 1);
    }

    public void n0(boolean z) {
        this.s0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            b0();
        }
    }

    public final void o0(int i) {
        this.t0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.d1 != i) {
            this.d1 = i;
            jy0 jy0Var = this.c;
            if (jy0Var != null) {
                jy0Var.invalidate(0, jy0Var.getMeasuredHeight() - jy0Var.x, jy0Var.getMeasuredWidth(), jy0Var.getMeasuredHeight());
            }
        }
    }

    @Override
    public void onBackPressed() {
        yoa yoaVar = this.Z0;
        if (yoaVar != null && yoaVar.L) {
            yoaVar.a(true);
        } else if (this.i1 == null) {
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
        o0(ave.u0(i, this.K0));
        Drawable drawable = this.t0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.d1, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.e1 = i;
    }

    public final void q0(boolean z) {
        this.j0 = z;
        this.h = z;
    }

    public final void r0(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.o0) {
            attributes.softInputMode = this.p0;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    @Override
    public final boolean s() {
        return !this.L;
    }

    public final void s0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.y0;
            if (i < arrayList.size()) {
                my0 my0Var = (my0) arrayList.get(i);
                my0Var.a.setTextColor(i2);
                my0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        this.R = charSequence;
        this.S = false;
    }

    @Override
    public void show() {
        long j;
        if (!pm.O1(getContext())) {
            return;
        }
        if (this.i1 != null) {
            c0();
        } else {
            super.show();
        }
        u0(true);
        if (this.o0) {
            getWindow().setSoftInputMode(this.p0);
        }
        int i = 0;
        this.L = false;
        AnimatorSet animatorSet = this.B0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B0 = null;
        }
        this.C0 = (byte) 0;
        ViewGroup viewGroup = this.b;
        Point point = pm.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.v0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.g0;
        sd sdVar = this.b0;
        if (z) {
            if (this.q0) {
                i = this.r0;
            }
            sdVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        sdVar.setAlpha(0);
        this.K = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (pm.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(pm.n, I()));
        }
        viewGroup2.setTranslationY(measuredHeight + i);
        b0();
        if (this.T0) {
            j = 0;
        } else {
            j = 150;
        }
        if (this.y) {
            j = 500;
        }
        o1 o1Var = new o1(this, (byte) 11);
        this.J = o1Var;
        pm.i3(o1Var, j);
    }

    public boolean t(Dialog dialog) {
        return false;
    }

    public void t0(int i) {
        this.g1 = i;
        jy0 jy0Var = this.c;
        if (jy0Var != null) {
            jy0Var.invalidate();
        }
        boolean z = false;
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
            if (pm.B(e(ave.u0(ave.U6, this.K0))) >= 0.721f) {
                z = true;
            }
            pm.o3(jy0Var, z);
            return;
        }
        pm.t3(this, this.g1, true, null);
        if (pm.B(this.g1) > 0.721d) {
            z = true;
        }
        pm.n3(this, z);
    }

    public final void u0(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            if (this.O0 > 0) {
                if (z) {
                    ws7.e().k(ws7.l1, Integer.valueOf(this.O0));
                } else {
                    ws7.e().k(ws7.m1, Integer.valueOf(this.O0));
                }
            }
        }
    }

    public final void v0(boolean z) {
        int i;
        this.c0 = z;
        int v0 = ave.v0(null, ave.m8, true);
        jy0 jy0Var = this.c;
        int systemUiVisibility = jy0Var.getSystemUiVisibility();
        if (this.c0 && v0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        jy0Var.setSystemUiVisibility(i);
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
        }
    }

    @Override
    public final boolean w() {
        jy0 jy0Var = this.c;
        if (jy0Var != null && jy0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void w0(View view, wx5 wx5Var, boolean z) {
        if ((wx5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            yoa M = M();
            if (M.L) {
                return;
            }
            bpa bpaVar = this.b1;
            if (bpaVar == null) {
                bpaVar = new bpa(M, this.a1, this.K0);
                this.b1 = bpaVar;
            }
            bpa bpaVar2 = bpaVar;
            if (!bpaVar.f) {
                bpaVar.e = view;
            }
            if (!bpaVar2.f) {
                bpaVar2.n = z;
            }
            wx5Var.p = new hy0(M, (byte) 0);
            M.h(bpaVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) wx5Var.H);
            return;
        }
        wx5Var.c0();
    }

    public final void x0() {
        int u0;
        boolean z;
        Drawable drawable;
        int u02;
        int i = this.e1;
        jy0 jy0Var = this.c;
        if (i >= 0 && (drawable = this.t0) != null && this.f1 != null && drawable.getColorFilter() == this.f1 && (u02 = ave.u0(this.e1, this.K0)) != this.d1) {
            Drawable drawable2 = this.t0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.f1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.d1 = u02;
            if (jy0Var != null) {
                jy0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.c1;
        if (i2 >= 0 && this.H0 < 0 && this.g1 == this.I0 && (u0 = ave.u0(i2, this.K0)) != this.I0) {
            this.I0 = u0;
            this.g1 = u0;
            if (jy0Var != null) {
                jy0Var.invalidate();
            }
            if (pm.B(u0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.i1 != null) {
                pm.o3(jy0Var, z);
                return;
            }
            pm.t3(this, u0, false, null);
            pm.n3(this, z);
        }
    }

    public boolean z() {
        return this.e0;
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

    public qbg V(qbg qbgVar) {
        return qbgVar;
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

    public void y(ArrayList arrayList, boolean z) {
    }

    public sy0(Context context, boolean z) {
        this(1, (wue) null, context, z);
    }

    public sy0(wue wueVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, wueVar, context, z);
    }
}
