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
public class i01 extends Dialog implements vi0 {
    public static final int j1 = 0;
    public d01 A0;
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
    public h8c K0;
    public boolean L;
    public boolean L0;
    public final boolean M;
    public boolean M0;
    public DialogInterface.OnClickListener N;
    public final rp N0;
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
    public final ka5 Y0;
    public byte Z;
    public e5b Z0;
    public int a;
    public Integer a0;
    public zi0 a1;
    public ViewGroup b;
    public final ud b0;
    public h5b b1;
    public final zz0 c;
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
    public final m93 m0;
    public boolean n;
    public a01 n0;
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
    public final vz0 z0;

    public i01(int i, h8c h8cVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = hwc.w0;
        this.M = true;
        ud udVar = new ud();
        this.b0 = udVar;
        this.c0 = true;
        int i2 = l8c.b5;
        this.d0 = i2;
        this.e0 = true;
        this.f0 = true;
        this.i0 = cn.m;
        this.l0 = (short) 400;
        this.m0 = m93.h;
        this.p0 = (byte) 16;
        this.q0 = true;
        this.r0 = (byte) 51;
        this.s0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = new ArrayList();
        this.z0 = new vz0(this, (byte) 1);
        this.E0 = 0.0f;
        this.H0 = l8c.U6;
        this.M0 = true;
        this.N0 = new rp((int[]) null);
        this.U0 = true;
        this.V0 = (byte) 51;
        this.Y0 = new ka5();
        this.c1 = -1;
        this.e1 = i2;
        this.h1 = -1L;
        this.K0 = h8cVar;
        if (i == 3) {
            cn.T(getWindow());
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
        h01 h01Var = new h01(y50.e(context, 2131232760));
        this.t0 = h01Var;
        int u0 = l8c.u0(i2, this.K0);
        this.d1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        h01Var.setColorFilter(porterDuffColorFilter);
        this.t0.getPadding(rect);
        this.v0 = rect.left;
        this.u0 = rect.top;
        zz0 zz0Var = new zz0(this, getContext());
        this.c = zz0Var;
        zz0Var.setClipChildren(false);
        zz0Var.setClipToPadding(false);
        zz0Var.setBackground(udVar);
        this.o0 = z;
        if (i == 1) {
            zz0Var.setFitsSystemWindows(true);
            zz0Var.setOnApplyWindowInsetsListener(new zy0(this, (byte) 1));
        }
        if (i3 >= 30) {
            zz0Var.setSystemUiVisibility(1792);
        } else {
            zz0Var.setSystemUiVisibility(1280);
        }
        udVar.setAlpha(0);
        if (i == 3) {
            sp0 sp0Var = new sp0(this);
            WeakHashMap weakHashMap = m4d.a;
            e4d.i(zz0Var, sp0Var);
        }
    }

    public boolean A() {
        return this.e0;
    }

    public boolean B() {
        return this.f0;
    }

    public boolean C(MotionEvent motionEvent) {
        return false;
    }

    public void D() {
        e eVar = this.i1;
        if (eVar != null) {
            eVar.removeSheet(this);
            cn.F2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            tk4.g(e, false);
        }
    }

    public final void E() {
        H(l8c.U6);
    }

    public final void F(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.H0 = -1;
        this.c1 = -1;
        this.I0 = i;
        t0(i);
    }

    public final void H(int i) {
        F(l8c.u0(i, this.K0));
        this.c1 = i;
    }

    public final int I() {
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

    public int J() {
        return (int) (this.U * 1.0f);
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

    public final e5b N() {
        if (this.Z0 == null) {
            ka5 ka5Var = new ka5();
            zz0 zz0Var = this.c;
            ka5Var.i(zz0Var);
            zi0 zi0Var = new zi0(ka5Var, new sp0(this));
            this.a1 = zi0Var;
            zi0Var.k(zz0Var, null, this.K0);
            this.a1.p = new ud0(this, (byte) 2);
            e5b e5bVar = new e5b(getContext());
            this.Z0 = e5bVar;
            zz0Var.addView(e5bVar, mgf.c(-1.0f, -1));
        }
        return this.Z0;
    }

    public ArrayList O() {
        return null;
    }

    public final int P(int i) {
        return l8c.u0(i, this.K0);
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
        m0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (!cn.S1()) {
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
        zz0 zz0Var = this.c;
        if (zz0Var != null) {
            zz0Var.invalidate();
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
        zz0 zz0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.i1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.i1.getLayoutContainer().getWindowToken(), 2)) {
                    cn.h3(new vz0(this, (byte) 0), 80L);
                } else {
                    cn.F2(zz0Var);
                    this.i1.getLayoutContainer().addView(zz0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(zz0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.c0 && l8c.v0(null, l8c.m8, true) == -1) {
            zz0Var.setSystemUiVisibility(zz0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            me meVar = new me((byte) 5, getContext(), this);
            this.b = meVar;
            meVar.setBackgroundDrawable(this.t0);
            ViewGroup viewGroup = this.b;
            int i5 = this.v0;
            if (this.w0) {
                i3 = cn.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.u0) - 1;
            int i7 = this.v0;
            if (this.x0) {
                i4 = cn.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        zz0Var.addView(this.b, 0, mgf.e(-1, -2, 80));
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.H = frameLayout;
            zz0Var.addView(frameLayout, zz0Var.indexOfChild(this.b) + 1, mgf.e(-1, -2, 80));
        }
        if (this.R != null) {
            a01 a01Var = new a01((byte) 0, getContext(), this);
            this.n0 = a01Var;
            a01Var.setText(this.R);
            boolean z = this.S;
            a01 a01Var2 = this.n0;
            if (z) {
                n9c.X(a01Var2, l8c.d5, this.K0);
                this.n0.setTextSize(1, 20.0f);
                this.n0.setTypeface(cn.o());
                a01 a01Var3 = this.n0;
                int M = cn.M(21.0f);
                if (this.T) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                a01Var3.setPadding(M, cn.M(f3), cn.M(21.0f), cn.M(8.0f));
            } else {
                n9c.X(a01Var2, l8c.k5, this.K0);
                this.n0.setTextSize(1, 16.0f);
                a01 a01Var4 = this.n0;
                int M2 = cn.M(16.0f);
                if (this.T) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                a01Var4.setPadding(M2, cn.M(f), cn.M(16.0f), cn.M(8.0f));
            }
            boolean z2 = this.T;
            a01 a01Var5 = this.n0;
            if (z2) {
                a01Var5.setSingleLine(false);
                this.n0.setMaxLines(5);
                this.n0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                a01Var5.setLines(1);
                this.n0.setSingleLine(true);
                this.n0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.n0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            a01 a01Var6 = this.n0;
            if (this.T) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(a01Var6, mgf.c(f2, -1));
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
                zz0Var.setClipToPadding(false);
                zz0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.Q, mgf.d(-1, -2.0f, this.V0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).topMargin = cn.M(f4) + (-this.u0);
            } else {
                viewGroup4.addView(this.Q, mgf.d(-1, -2.0f, this.V0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.O != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.O;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    c01 c01Var = new c01(this.Z, this.K0, getContext());
                    CharSequence charSequence = this.O[i8];
                    int[] iArr = this.P;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    c01Var.a(charSequence, i2, null, this.S);
                    this.b.addView(c01Var, mgf.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    c01Var.setTag(Integer.valueOf(i8));
                    c01Var.setOnClickListener(new mi(this, (byte) 1));
                    this.y0.add(c01Var);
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
                zz0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            cn.m(attributes);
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
        d01 d01Var = this.A0;
        if ((d01Var != null && !d01Var.b()) || this.L) {
            return;
        }
        this.L = true;
        e5b e5bVar = this.Z0;
        if (e5bVar != null) {
            e5bVar.a(false);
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
            cn.g3(new vz0(this, (byte) 2));
            j = 0;
        } else {
            cn.x1(this.c);
            this.C0 = (byte) 2;
            ValueAnimator valueAnimator = this.D0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.D0 = ofFloat;
            ofFloat.addUpdateListener(new wz0(this, (byte) 2));
            this.B0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.W0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, cn.M(48.0f));
                    ofFloat2.addUpdateListener(new wz0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(cn.n, J())) + cn.M(10.0f) + L() + this.e);
                    ofFloat3.addUpdateListener(new wz0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.b0, up.d, 0));
            arrayList.add(this.D0);
            z(arrayList, false);
            this.B0.playTogether(arrayList);
            boolean z = this.W0;
            AnimatorSet animatorSet2 = this.B0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.B0.setInterpolator(m93.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.B0.setInterpolator(m93.g);
            }
            this.B0.addListener(new b01(this, (byte) 1));
            j38.e().k(j38.l1, 512);
            this.B0.start();
        }
        w51 w51Var = w51.x;
        if (w51Var != null && w51Var.m && w51Var.s) {
            if (j > 0) {
                w51Var.c(((float) j) * 0.6f, pq7.f1().getBoolean("view_animations", true));
            } else {
                w51Var.b();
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
        if (x() && (viewGroup = this.b) != null) {
            if (this.W0) {
                f = viewGroup.getAlpha();
            } else {
                int M = cn.M(10.0f) + L() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(cn.n, J()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return or2.f(f, i, this.I0);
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

    @Override
    public d61 j() {
        return new d61(this.H, this.K0);
    }

    public void j0(float f) {
        zz0 zz0Var = this.c;
        if (zz0Var != null) {
            zz0Var.invalidate();
        }
    }

    public void l0() {
        if ((this instanceof e8c) && !this.X0) {
            this.X0 = true;
            try {
                try {
                    ((e8c) this).updateColors();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } finally {
                this.X0 = false;
            }
        }
    }

    @Override
    public void m(Runnable runnable) {
        this.J0 = new rf(runnable, (byte) 1);
    }

    public final void m0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || cn.E) && this.i0 != systemWindowInsetTop) {
            this.i0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        h0();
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
            zz0 zz0Var = this.c;
            if (zz0Var != null) {
                zz0Var.invalidate(0, zz0Var.getMeasuredHeight() - zz0Var.x, zz0Var.getMeasuredWidth(), zz0Var.getMeasuredHeight());
            }
        }
    }

    @Override
    public void onBackPressed() {
        e5b e5bVar = this.Z0;
        if (e5bVar != null && e5bVar.L) {
            e5bVar.a(true);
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
        o0(l8c.u0(i, this.K0));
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
                c01 c01Var = (c01) arrayList.get(i);
                c01Var.a.setTextColor(i2);
                c01Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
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
        if (!cn.O1(getContext())) {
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
        Point point = cn.q;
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
        float measuredHeight = (cn.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(cn.n, J()));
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
        cn.h3(o1Var, j);
    }

    @Override
    public boolean t(Dialog dialog) {
        return false;
    }

    public void t0(int i) {
        this.g1 = i;
        zz0 zz0Var = this.c;
        if (zz0Var != null) {
            zz0Var.invalidate();
        }
        boolean z = false;
        if (this.i1 != null) {
            LaunchActivity.O1.H(true, true, true);
            if (cn.B(e(l8c.u0(l8c.U6, this.K0))) >= 0.721f) {
                z = true;
            }
            cn.n3(zz0Var, z);
            return;
        }
        cn.s3(this, this.g1, true, null);
        if (cn.B(this.g1) > 0.721d) {
            z = true;
        }
        cn.m3(this, z);
    }

    public final void u0(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            if (this.O0 > 0) {
                if (z) {
                    j38.e().k(j38.l1, Integer.valueOf(this.O0));
                } else {
                    j38.e().k(j38.m1, Integer.valueOf(this.O0));
                }
            }
        }
    }

    public final void w0(boolean z) {
        int i;
        this.c0 = z;
        int v0 = l8c.v0(null, l8c.m8, true);
        zz0 zz0Var = this.c;
        int systemUiVisibility = zz0Var.getSystemUiVisibility();
        if (this.c0 && v0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        zz0Var.setSystemUiVisibility(i);
        if (this.i1 != null) {
            LaunchActivity.O1.H(true, true, true);
        }
    }

    @Override
    public final boolean x() {
        zz0 zz0Var = this.c;
        if (zz0Var != null && zz0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void x0(View view, g76 g76Var, boolean z) {
        if ((g76Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            e5b N = N();
            if (N.L) {
                return;
            }
            h5b h5bVar = this.b1;
            if (h5bVar == null) {
                h5bVar = new h5b(N, this.a1, this.K0);
                this.b1 = h5bVar;
            }
            h5b h5bVar2 = h5bVar;
            if (!h5bVar.f) {
                h5bVar.e = view;
            }
            if (!h5bVar2.f) {
                h5bVar2.n = z;
            }
            g76Var.p = new xz0(N, (byte) 0);
            N.f(h5bVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) g76Var.H);
            return;
        }
        g76Var.c0();
    }

    public final void y0() {
        int u0;
        boolean z;
        Drawable drawable;
        int u02;
        int i = this.e1;
        zz0 zz0Var = this.c;
        if (i >= 0 && (drawable = this.t0) != null && this.f1 != null && drawable.getColorFilter() == this.f1 && (u02 = l8c.u0(this.e1, this.K0)) != this.d1) {
            Drawable drawable2 = this.t0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.f1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.d1 = u02;
            if (zz0Var != null) {
                zz0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.c1;
        if (i2 >= 0 && this.H0 < 0 && this.g1 == this.I0 && (u0 = l8c.u0(i2, this.K0)) != this.I0) {
            this.I0 = u0;
            this.g1 = u0;
            if (zz0Var != null) {
                zz0Var.invalidate();
            }
            if (cn.B(u0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.i1 != null) {
                cn.n3(zz0Var, z);
                return;
            }
            cn.s3(this, u0, false, null);
            cn.m3(this, z);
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

    public rqd V(rqd rqdVar) {
        return rqdVar;
    }

    public void W(Configuration configuration) {
    }

    @Override
    public final void b(boolean z) {
    }

    @Override
    public final void g(int i) {
    }

    public void y(HashSet hashSet) {
    }

    public void z(ArrayList arrayList, boolean z) {
    }

    public i01(Context context, boolean z) {
        this(1, (h8c) null, context, z);
    }

    public i01(h8c h8cVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, h8cVar, context, z);
    }
}
