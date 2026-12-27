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
public class d01 extends Dialog implements si0 {
    public static final int j1 = 0;
    public yz0 A0;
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
    public krd K0;
    public boolean L;
    public boolean L0;
    public final boolean M;
    public boolean M0;
    public DialogInterface.OnClickListener N;
    public final pp N0;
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
    public final ea5 Y0;
    public byte Z;
    public w4b Z0;
    public int a;
    public Integer a0;
    public wi0 a1;
    public ViewGroup b;
    public final ud b0;
    public z4b b1;
    public final uz0 c;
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
    public final d93 m0;
    public boolean n;
    public vz0 n0;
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
    public final qz0 z0;

    public d01(int i, krd krdVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = mfe.w0;
        this.M = true;
        ud udVar = new ud();
        this.b0 = udVar;
        this.c0 = true;
        int i2 = ord.b5;
        this.d0 = i2;
        this.e0 = true;
        this.f0 = true;
        this.i0 = an.m;
        this.l0 = (short) 400;
        this.m0 = d93.h;
        this.p0 = (byte) 16;
        this.q0 = true;
        this.r0 = (byte) 51;
        this.s0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = new ArrayList();
        this.z0 = new qz0(this, (byte) 1);
        this.E0 = 0.0f;
        this.H0 = ord.U6;
        this.M0 = true;
        this.N0 = new pp((int[]) null);
        this.U0 = true;
        this.V0 = (byte) 51;
        this.Y0 = new ea5();
        this.c1 = -1;
        this.e1 = i2;
        this.h1 = -1L;
        this.K0 = krdVar;
        if (i == 3) {
            an.T(getWindow());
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
        c01 c01Var = new c01(w50.e(context, 2131232760));
        this.t0 = c01Var;
        int u0 = ord.u0(i2, this.K0);
        this.d1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        c01Var.setColorFilter(porterDuffColorFilter);
        this.t0.getPadding(rect);
        this.v0 = rect.left;
        this.u0 = rect.top;
        uz0 uz0Var = new uz0(this, getContext());
        this.c = uz0Var;
        uz0Var.setClipChildren(false);
        uz0Var.setClipToPadding(false);
        uz0Var.setBackground(udVar);
        this.o0 = z;
        if (i == 1) {
            uz0Var.setFitsSystemWindows(true);
            uz0Var.setOnApplyWindowInsetsListener(new uy0(this, (byte) 1));
        }
        if (i3 >= 30) {
            uz0Var.setSystemUiVisibility(1792);
        } else {
            uz0Var.setSystemUiVisibility(1280);
        }
        udVar.setAlpha(0);
        if (i == 3) {
            op0 op0Var = new op0(this);
            WeakHashMap weakHashMap = sne.a;
            kne.i(uz0Var, op0Var);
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
            an.F2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            mk4.g(e, false);
        }
    }

    public final void D() {
        G(ord.U6);
    }

    public final void E(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.H0 = -1;
        this.c1 = -1;
        this.I0 = i;
        u0(i);
    }

    public final void G(int i) {
        E(ord.u0(i, this.K0));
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

    public final w4b M() {
        if (this.Z0 == null) {
            ea5 ea5Var = new ea5();
            uz0 uz0Var = this.c;
            ea5Var.i(uz0Var);
            wi0 wi0Var = new wi0(ea5Var, new op0(this));
            this.a1 = wi0Var;
            wi0Var.k(uz0Var, null, this.K0);
            this.a1.p = new sd0(this, (byte) 2);
            w4b w4bVar = new w4b(getContext());
            this.Z0 = w4bVar;
            uz0Var.addView(w4bVar, tzg.c(-1.0f, -1));
        }
        return this.Z0;
    }

    public ArrayList N() {
        return null;
    }

    public final int O(int i) {
        return ord.u0(i, this.K0);
    }

    public boolean Q(float f, float f2) {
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
        n0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (!an.S1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.i1 = eVar;
                ud udVar = this.b0;
                if (udVar != null) {
                    ((Paint) udVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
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
        uz0 uz0Var = this.c;
        if (uz0Var != null) {
            uz0Var.invalidate();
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
        uz0 uz0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.i1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.i1.getLayoutContainer().getWindowToken(), 2)) {
                    an.i3(new qz0(this, (byte) 0), 80L);
                } else {
                    an.F2(uz0Var);
                    this.i1.getLayoutContainer().addView(uz0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(uz0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.c0 && ord.v0(null, ord.m8, true) == -1) {
            uz0Var.setSystemUiVisibility(uz0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            me meVar = new me((byte) 5, getContext(), this);
            this.b = meVar;
            meVar.setBackgroundDrawable(this.t0);
            ViewGroup viewGroup = this.b;
            int i5 = this.v0;
            if (this.w0) {
                i3 = an.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.u0) - 1;
            int i7 = this.v0;
            if (this.x0) {
                i4 = an.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        uz0Var.addView(this.b, 0, tzg.e(-1, -2, 80));
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.H = frameLayout;
            uz0Var.addView(frameLayout, uz0Var.indexOfChild(this.b) + 1, tzg.e(-1, -2, 80));
        }
        if (this.R != null) {
            vz0 vz0Var = new vz0((byte) 0, getContext(), this);
            this.n0 = vz0Var;
            vz0Var.setText(this.R);
            boolean z = this.S;
            vz0 vz0Var2 = this.n0;
            if (z) {
                qsd.X(vz0Var2, ord.d5, this.K0);
                this.n0.setTextSize(1, 20.0f);
                this.n0.setTypeface(an.o());
                vz0 vz0Var3 = this.n0;
                int M = an.M(21.0f);
                if (this.T) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                vz0Var3.setPadding(M, an.M(f3), an.M(21.0f), an.M(8.0f));
            } else {
                qsd.X(vz0Var2, ord.k5, this.K0);
                this.n0.setTextSize(1, 16.0f);
                vz0 vz0Var4 = this.n0;
                int M2 = an.M(16.0f);
                if (this.T) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                vz0Var4.setPadding(M2, an.M(f), an.M(16.0f), an.M(8.0f));
            }
            boolean z2 = this.T;
            vz0 vz0Var5 = this.n0;
            if (z2) {
                vz0Var5.setSingleLine(false);
                this.n0.setMaxLines(5);
                this.n0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                vz0Var5.setLines(1);
                this.n0.setSingleLine(true);
                this.n0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.n0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            vz0 vz0Var6 = this.n0;
            if (this.T) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(vz0Var6, tzg.c(f2, -1));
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
                uz0Var.setClipToPadding(false);
                uz0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.Q, tzg.d(-1, -2.0f, this.V0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).topMargin = an.M(f4) + (-this.u0);
            } else {
                viewGroup4.addView(this.Q, tzg.d(-1, -2.0f, this.V0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.O != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.O;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    xz0 xz0Var = new xz0(this.Z, this.K0, getContext());
                    CharSequence charSequence = this.O[i8];
                    int[] iArr = this.P;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    xz0Var.a(charSequence, i2, null, this.S);
                    this.b.addView(xz0Var, tzg.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    xz0Var.setTag(Integer.valueOf(i8));
                    xz0Var.setOnClickListener(new li(this, (byte) 1));
                    this.y0.add(xz0Var);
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
                uz0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            an.m(attributes);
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
        yz0 yz0Var = this.A0;
        if ((yz0Var != null && !yz0Var.b()) || this.L) {
            return;
        }
        this.L = true;
        w4b w4bVar = this.Z0;
        if (w4bVar != null) {
            w4bVar.a(false);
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
        h0();
        if (this.P0) {
            an.h3(new qz0(this, (byte) 2));
            j = 0;
        } else {
            an.x1(this.c);
            this.C0 = (byte) 2;
            ValueAnimator valueAnimator = this.D0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.D0 = ofFloat;
            ofFloat.addUpdateListener(new rz0(this, (byte) 2));
            this.B0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.W0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, an.M(48.0f));
                    ofFloat2.addUpdateListener(new rz0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(an.n, I())) + an.M(10.0f) + K() + this.e);
                    ofFloat3.addUpdateListener(new rz0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.b0, sp.d, 0));
            arrayList.add(this.D0);
            y(arrayList, false);
            this.B0.playTogether(arrayList);
            boolean z = this.W0;
            AnimatorSet animatorSet2 = this.B0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.B0.setInterpolator(d93.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.B0.setInterpolator(d93.g);
            }
            this.B0.addListener(new wz0(this, (byte) 1));
            e38.e().k(e38.l1, 512);
            this.B0.start();
        }
        q51 q51Var = q51.x;
        if (q51Var != null && q51Var.m && q51Var.s) {
            if (j > 0) {
                q51Var.c(((float) j) * 0.6f, kq7.g1().getBoolean("view_animations", true));
            } else {
                q51Var.b();
            }
        }
        v0(false);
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
                int M = an.M(10.0f) + K() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(an.n, I()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return gr2.f(f, i, this.I0);
    }

    @Override
    public boolean f() {
        return this.c0;
    }

    public boolean f0(View view) {
        return false;
    }

    public boolean g0() {
        return false;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public x51 j() {
        return new x51(this.H, this.K0);
    }

    public void k0(float f) {
        uz0 uz0Var = this.c;
        if (uz0Var != null) {
            uz0Var.invalidate();
        }
    }

    public void m(Runnable runnable) {
        this.J0 = new qf(runnable, (byte) 1);
    }

    public void m0() {
        if ((this instanceof hrd) && !this.X0) {
            this.X0 = true;
            try {
                try {
                    ((hrd) this).updateColors();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } finally {
                this.X0 = false;
            }
        }
    }

    public final void n0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || an.E) && this.i0 != systemWindowInsetTop) {
            this.i0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        i0();
    }

    public void o0(boolean z) {
        this.s0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            b0();
        }
    }

    @Override
    public void onBackPressed() {
        w4b w4bVar = this.Z0;
        if (w4bVar != null && w4bVar.L) {
            w4bVar.a(true);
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
        this.t0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.d1 != i) {
            this.d1 = i;
            uz0 uz0Var = this.c;
            if (uz0Var != null) {
                uz0Var.invalidate(0, uz0Var.getMeasuredHeight() - uz0Var.x, uz0Var.getMeasuredWidth(), uz0Var.getMeasuredHeight());
            }
        }
    }

    public final void q0(int i) {
        p0(ord.u0(i, this.K0));
        Drawable drawable = this.t0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.d1, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.e1 = i;
    }

    public final void r0(boolean z) {
        this.j0 = z;
        this.h = z;
    }

    @Override
    public final boolean s() {
        return !this.L;
    }

    public final void s0(boolean z) {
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
    public void setTitle(CharSequence charSequence) {
        this.R = charSequence;
        this.S = false;
    }

    @Override
    public void show() {
        long j;
        if (!an.O1(getContext())) {
            return;
        }
        if (this.i1 != null) {
            c0();
        } else {
            super.show();
        }
        v0(true);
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
        Point point = an.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.v0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.g0;
        ud udVar = this.b0;
        if (z) {
            if (this.q0) {
                i = this.r0;
            }
            udVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            b0();
            return;
        }
        udVar.setAlpha(0);
        this.K = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (an.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(an.n, I()));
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
        o1 o1Var = new o1(this, (byte) 10);
        this.J = o1Var;
        an.i3(o1Var, j);
    }

    @Override
    public boolean t(Dialog dialog) {
        return false;
    }

    public final void t0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.y0;
            if (i < arrayList.size()) {
                xz0 xz0Var = (xz0) arrayList.get(i);
                xz0Var.a.setTextColor(i2);
                xz0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public void u0(int i) {
        this.g1 = i;
        uz0 uz0Var = this.c;
        if (uz0Var != null) {
            uz0Var.invalidate();
        }
        boolean z = false;
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
            if (an.B(e(ord.u0(ord.U6, this.K0))) >= 0.721f) {
                z = true;
            }
            an.o3(uz0Var, z);
            return;
        }
        an.t3(this, this.g1, true, null);
        if (an.B(this.g1) > 0.721d) {
            z = true;
        }
        an.n3(this, z);
    }

    public final void v0(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            if (this.O0 > 0) {
                if (z) {
                    e38.e().k(e38.l1, Integer.valueOf(this.O0));
                } else {
                    e38.e().k(e38.m1, Integer.valueOf(this.O0));
                }
            }
        }
    }

    @Override
    public final boolean w() {
        uz0 uz0Var = this.c;
        if (uz0Var != null && uz0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void w0(boolean z) {
        int i;
        this.c0 = z;
        int v0 = ord.v0(null, ord.m8, true);
        uz0 uz0Var = this.c;
        int systemUiVisibility = uz0Var.getSystemUiVisibility();
        if (this.c0 && v0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        uz0Var.setSystemUiVisibility(i);
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
        }
    }

    public final void x0(View view, y66 y66Var, boolean z) {
        if ((y66Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            w4b M = M();
            if (M.L) {
                return;
            }
            z4b z4bVar = this.b1;
            if (z4bVar == null) {
                z4bVar = new z4b(M, this.a1, this.K0);
                this.b1 = z4bVar;
            }
            z4b z4bVar2 = z4bVar;
            if (!z4bVar.f) {
                z4bVar.e = view;
            }
            if (!z4bVar2.f) {
                z4bVar2.n = z;
            }
            y66Var.p = new sz0(M, (byte) 0);
            M.h(z4bVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y66Var.H);
            return;
        }
        y66Var.c0();
    }

    public final void y0() {
        int u0;
        boolean z;
        Drawable drawable;
        int u02;
        int i = this.e1;
        uz0 uz0Var = this.c;
        if (i >= 0 && (drawable = this.t0) != null && this.f1 != null && drawable.getColorFilter() == this.f1 && (u02 = ord.u0(this.e1, this.K0)) != this.d1) {
            Drawable drawable2 = this.t0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.f1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.d1 = u02;
            if (uz0Var != null) {
                uz0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.c1;
        if (i2 >= 0 && this.H0 < 0 && this.g1 == this.I0 && (u0 = ord.u0(i2, this.K0)) != this.I0) {
            this.I0 = u0;
            this.g1 = u0;
            if (uz0Var != null) {
                uz0Var.invalidate();
            }
            if (an.B(u0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.i1 != null) {
                an.o3(uz0Var, z);
                return;
            }
            an.t3(this, u0, false, null);
            an.n3(this, z);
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

    public void h0() {
    }

    public void i0() {
    }

    public void j0() {
    }

    public void l0() {
    }

    public void T(Canvas canvas) {
    }

    public w9f V(w9f w9fVar) {
        return w9fVar;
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

    public d01(Context context, boolean z) {
        this(1, (krd) null, context, z);
    }

    public d01(krd krdVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, krdVar, context, z);
    }
}
