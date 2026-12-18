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
public class jz0 extends Dialog implements uh0 {
    public static final int j1 = 0;
    public ez0 A0;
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
    public f6c K0;
    public boolean L;
    public boolean L0;
    public final boolean M;
    public boolean M0;
    public DialogInterface.OnClickListener N;
    public final ro N0;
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
    public final b95 Y0;
    public byte Z;
    public i3b Z0;
    public int a;
    public Integer a0;
    public zh0 a1;
    public ViewGroup b;
    public final sc b0;
    public l3b b1;
    public final az0 c;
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
    public final i83 m0;
    public boolean n;
    public bz0 n0;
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
    public final wy0 z0;

    public jz0(int i, f6c f6cVar, Context context, boolean z) {
        super(context, 2131755352);
        this.a = ztc.w0;
        this.M = true;
        sc scVar = new sc();
        this.b0 = scVar;
        this.c0 = true;
        int i2 = j6c.b5;
        this.d0 = i2;
        this.e0 = true;
        this.f0 = true;
        this.i0 = cm.m;
        this.l0 = (short) 400;
        this.m0 = i83.h;
        this.p0 = (byte) 16;
        this.q0 = true;
        this.r0 = (byte) 51;
        this.s0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = new ArrayList();
        this.z0 = new wy0(this, (byte) 1);
        this.E0 = 0.0f;
        this.H0 = j6c.U6;
        this.M0 = true;
        this.N0 = new ro((int[]) null);
        this.U0 = true;
        this.V0 = (byte) 51;
        this.Y0 = new b95();
        this.c1 = -1;
        this.e1 = i2;
        this.h1 = -1L;
        this.K0 = j6c.a1(f6cVar);
        if (i == 3) {
            cm.T(getWindow());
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
        iz0 iz0Var = new iz0(y40.e(context, 2131232759));
        this.t0 = iz0Var;
        int u0 = j6c.u0(i2, this.K0);
        this.d1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        iz0Var.setColorFilter(porterDuffColorFilter);
        this.t0.getPadding(rect);
        this.v0 = rect.left;
        this.u0 = rect.top;
        az0 az0Var = new az0(this, getContext());
        this.c = az0Var;
        az0Var.setClipChildren(false);
        az0Var.setClipToPadding(false);
        az0Var.setBackground(scVar);
        this.o0 = z;
        if (i == 1) {
            az0Var.setFitsSystemWindows(true);
            az0Var.setOnApplyWindowInsetsListener(new ay0(this, (byte) 1));
        }
        if (i3 >= 30) {
            az0Var.setSystemUiVisibility(1792);
        } else {
            az0Var.setSystemUiVisibility(1280);
        }
        scVar.setAlpha(0);
        if (i == 3) {
            so0 so0Var = new so0(this);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(az0Var, so0Var);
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
            cm.E2(this.c);
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            pj4.g(e, false);
        }
    }

    public final void D() {
        G(j6c.U6);
    }

    public final void E(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.H0 = -1;
        this.c1 = -1;
        this.I0 = i;
        s0(i);
    }

    public final void G(int i) {
        E(j6c.u0(i, this.K0));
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
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int K() {
        WindowInsets windowInsets = this.f;
        if (windowInsets != null) {
            return (int) (windowInsets.getSystemWindowInsetLeft() * 1.0f);
        }
        return 0;
    }

    public final i3b M() {
        if (this.Z0 == null) {
            b95 b95Var = new b95();
            az0 az0Var = this.c;
            b95Var.i(az0Var);
            zh0 zh0Var = new zh0(b95Var, new so0(this));
            this.a1 = zh0Var;
            zh0Var.k(az0Var, null, this.K0);
            this.a1.p = new uc0(this, (byte) 2);
            i3b i3bVar = new i3b(getContext());
            this.Z0 = i3bVar;
            az0Var.addView(i3bVar, zdf.c(-1.0f, -1));
        }
        return this.Z0;
    }

    public ArrayList N() {
        return null;
    }

    public final int O(int i) {
        return j6c.u0(i, this.K0);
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

    public final WindowInsets Q(WindowInsets windowInsets) {
        l0(windowInsets);
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void T(e eVar) {
        if (!cm.R1()) {
            if (eVar == null || !eVar.isSupportEdgeToEdge()) {
                this.i1 = eVar;
                sc scVar = this.b0;
                if (scVar != null) {
                    ((Paint) scVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                }
            }
        }
    }

    public boolean Y(MotionEvent motionEvent) {
        return false;
    }

    public void Z(float f) {
        az0 az0Var = this.c;
        if (az0Var != null) {
            az0Var.invalidate();
        }
    }

    @Override
    public final void a(boolean z) {
        dismiss();
    }

    public final void b0() {
        Window window;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        int i4;
        e eVar = this.i1;
        az0 az0Var = this.c;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.i1.getLayoutContainer() != null) {
                if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.i1.getLayoutContainer().getWindowToken(), 2)) {
                    cm.g3(new wy0(this, (byte) 0), 80L);
                } else {
                    cm.E2(az0Var);
                    this.i1.getLayoutContainer().addView(az0Var);
                }
                window = null;
            } else {
                return;
            }
        } else {
            window = getWindow();
            window.setWindowAnimations(2131755178);
            setContentView(az0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.c0 && j6c.v0(null, j6c.m8, true) == -1) {
            az0Var.setSystemUiVisibility(az0Var.getSystemUiVisibility() | 8192);
        }
        if (this.b == null) {
            ld ldVar = new ld((byte) 5, getContext(), this);
            this.b = ldVar;
            ldVar.setBackgroundDrawable(this.t0);
            ViewGroup viewGroup = this.b;
            int i5 = this.v0;
            if (this.w0) {
                i3 = cm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = (i3 + this.u0) - 1;
            int i7 = this.v0;
            if (this.x0) {
                i4 = cm.M(8.0f);
            } else {
                i4 = 0;
            }
            viewGroup.setPadding(i5, i6, i7, i4);
        }
        this.b.setVisibility(4);
        az0Var.addView(this.b, 0, zdf.e(-1, -2, 80));
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.H = frameLayout;
            az0Var.addView(frameLayout, az0Var.indexOfChild(this.b) + 1, zdf.e(-1, -2, 80));
        }
        if (this.R != null) {
            bz0 bz0Var = new bz0((byte) 0, getContext(), this);
            this.n0 = bz0Var;
            bz0Var.setText(this.R);
            boolean z = this.S;
            bz0 bz0Var2 = this.n0;
            if (z) {
                m7c.X(bz0Var2, j6c.d5, this.K0);
                this.n0.setTextSize(1, 20.0f);
                this.n0.setTypeface(cm.o());
                bz0 bz0Var3 = this.n0;
                int M = cm.M(21.0f);
                if (this.T) {
                    f3 = 14.0f;
                } else {
                    f3 = 6.0f;
                }
                bz0Var3.setPadding(M, cm.M(f3), cm.M(21.0f), cm.M(8.0f));
            } else {
                m7c.X(bz0Var2, j6c.k5, this.K0);
                this.n0.setTextSize(1, 16.0f);
                bz0 bz0Var4 = this.n0;
                int M2 = cm.M(16.0f);
                if (this.T) {
                    f = 8.0f;
                } else {
                    f = 0.0f;
                }
                bz0Var4.setPadding(M2, cm.M(f), cm.M(16.0f), cm.M(8.0f));
            }
            boolean z2 = this.T;
            bz0 bz0Var5 = this.n0;
            if (z2) {
                bz0Var5.setSingleLine(false);
                this.n0.setMaxLines(5);
                this.n0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                bz0Var5.setLines(1);
                this.n0.setSingleLine(true);
                this.n0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.n0.setGravity(16);
            ViewGroup viewGroup2 = this.b;
            bz0 bz0Var6 = this.n0;
            if (this.T) {
                f2 = -2.0f;
            } else {
                f2 = 48.0f;
            }
            viewGroup2.addView(bz0Var6, zdf.c(f2, -1));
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
                az0Var.setClipToPadding(false);
                az0Var.setClipChildren(false);
                float f4 = i;
                this.b.addView(this.Q, zdf.d(-1, -2.0f, this.V0, 0.0f, f4, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).topMargin = cm.M(f4) + (-this.u0);
            } else {
                viewGroup4.addView(this.Q, zdf.d(-1, -2.0f, this.V0, 0.0f, i, 0.0f, 0.0f));
            }
        } else if (this.O != null) {
            int i8 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.O;
                if (i8 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i8] != null) {
                    dz0 dz0Var = new dz0(this.Z, this.K0, getContext());
                    CharSequence charSequence = this.O[i8];
                    int[] iArr = this.P;
                    if (iArr != null) {
                        i2 = iArr[i8];
                    } else {
                        i2 = 0;
                    }
                    dz0Var.a(charSequence, i2, null, this.S);
                    this.b.addView(dz0Var, zdf.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    dz0Var.setTag(Integer.valueOf(i8));
                    dz0Var.setOnClickListener(new mh(this, (byte) 1));
                    this.y0.add(dz0Var);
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
                az0Var.setSystemUiVisibility(1284);
            }
            attributes.height = -1;
            cm.m(attributes);
            window.setAttributes(attributes);
        }
    }

    public boolean c0(View view) {
        return false;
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
        ez0 ez0Var = this.A0;
        if ((ez0Var != null && !ez0Var.b()) || this.L) {
            return;
        }
        this.L = true;
        i3b i3bVar = this.Z0;
        if (i3bVar != null) {
            i3bVar.a(false);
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
        f0();
        if (this.P0) {
            cm.f3(new wy0(this, (byte) 2));
            j = 0;
        } else {
            cm.w1(this.c);
            this.C0 = (byte) 2;
            ValueAnimator valueAnimator = this.D0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.D0 = ofFloat;
            ofFloat.addUpdateListener(new xy0(this, (byte) 2));
            this.B0 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                if (this.W0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_X, cm.M(48.0f));
                    ofFloat2.addUpdateListener(new xy0(this, (byte) 3));
                    arrayList.add(ofFloat2);
                    arrayList.add(ObjectAnimator.ofFloat(this.b, View.ALPHA, 0.0f));
                } else {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, View.TRANSLATION_Y, Math.max(0, Math.min(cm.n, I())) + cm.M(10.0f) + J() + this.e);
                    ofFloat3.addUpdateListener(new xy0(this, (byte) 4));
                    arrayList.add(ofFloat3);
                }
            }
            arrayList.add(ObjectAnimator.ofInt(this.b0, uo.d, 0));
            arrayList.add(this.D0);
            y(arrayList, false);
            this.B0.playTogether(arrayList);
            boolean z = this.W0;
            AnimatorSet animatorSet2 = this.B0;
            if (z) {
                animatorSet2.setDuration(200L);
                this.B0.setInterpolator(i83.f);
                j = 0;
            } else {
                j = 250;
                animatorSet2.setDuration(250L);
                this.B0.setInterpolator(i83.g);
            }
            this.B0.addListener(new cz0(this, (byte) 1));
            v18.e().k(v18.l1, 512);
            this.B0.start();
        }
        w41 w41Var = w41.x;
        if (w41Var != null && w41Var.m && w41Var.s) {
            if (j > 0) {
                w41Var.c(((float) j) * 0.6f, ep7.e1().getBoolean("view_animations", true));
            } else {
                w41Var.b();
            }
        }
        t0(false);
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
                int M = cm.M(10.0f) + J() + this.e;
                int i2 = 0;
                if (this.s) {
                    i2 = Math.max(0, Math.min(cm.n, I()));
                }
                f = Utilities.l(1.0f - (this.b.getTranslationY() / (M + i2)));
            }
        } else {
            f = 0.0f;
        }
        return lq2.f(f, i, this.I0);
    }

    public boolean e0() {
        return false;
    }

    @Override
    public boolean f() {
        return this.c0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public void i0(float f) {
        az0 az0Var = this.c;
        if (az0Var != null) {
            az0Var.invalidate();
        }
    }

    public d51 j() {
        return new d51(this.H, this.K0);
    }

    public void k0() {
        if ((this instanceof c6c) && !this.X0) {
            this.X0 = true;
            try {
                try {
                    ((c6c) this).updateColors();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } finally {
                this.X0 = false;
            }
        }
    }

    public final void l0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || cm.E) && this.i0 != systemWindowInsetTop) {
            this.i0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        g0();
    }

    @Override
    public void m(Runnable runnable) {
        this.J0 = new qe(runnable, (byte) 1);
    }

    public void m0(boolean z) {
        this.s0 = z;
        if (!z) {
            this.b.setTranslationY(0.0f);
            a0();
        }
    }

    public final void n0(int i) {
        this.t0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.d1 != i) {
            this.d1 = i;
            az0 az0Var = this.c;
            if (az0Var != null) {
                az0Var.invalidate(0, az0Var.getMeasuredHeight() - az0Var.x, az0Var.getMeasuredWidth(), az0Var.getMeasuredHeight());
            }
        }
    }

    public final void o0(int i) {
        n0(j6c.u0(i, this.K0));
        Drawable drawable = this.t0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.d1, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.e1 = i;
    }

    @Override
    public void onBackPressed() {
        i3b i3bVar = this.Z0;
        if (i3bVar != null && i3bVar.L) {
            i3bVar.a(true);
        } else if (this.i1 == null) {
            super.onBackPressed();
        } else {
            dismiss();
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b0();
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public final void p() {
        onBackPressed();
    }

    public final void p0(boolean z) {
        this.j0 = z;
        this.h = z;
    }

    public final void q0(boolean z) {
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

    public final void r0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.y0;
            if (i < arrayList.size()) {
                dz0 dz0Var = (dz0) arrayList.get(i);
                dz0Var.a.setTextColor(i2);
                dz0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override
    public final boolean s() {
        return !this.L;
    }

    public void s0(int i) {
        this.g1 = i;
        az0 az0Var = this.c;
        if (az0Var != null) {
            az0Var.invalidate();
        }
        boolean z = false;
        if (this.i1 != null) {
            LaunchActivity.L1.G(true, true, true);
            if (cm.B(e(j6c.u0(j6c.U6, this.K0))) >= 0.721f) {
                z = true;
            }
            cm.m3(az0Var, z);
            return;
        }
        cm.r3(this, this.g1, true, null);
        if (cm.B(this.g1) > 0.721d) {
            z = true;
        }
        cm.l3(this, z);
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        this.R = charSequence;
        this.S = false;
    }

    @Override
    public void show() {
        long j;
        if (!cm.N1(getContext())) {
            return;
        }
        if (this.i1 != null) {
            b0();
        } else {
            super.show();
        }
        t0(true);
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
        Point point = cm.q;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.v0 << 1), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        boolean z = this.g0;
        sc scVar = this.b0;
        if (z) {
            if (this.q0) {
                i = this.r0;
            }
            scVar.setAlpha(i);
            this.b.setTranslationY(0.0f);
            a0();
            return;
        }
        scVar.setAlpha(0);
        this.K = 2;
        ViewGroup viewGroup2 = this.b;
        float measuredHeight = (cm.m * 1.0f) + viewGroup2.getMeasuredHeight();
        if (this.s) {
            i = Math.max(0, Math.min(cm.n, I()));
        }
        viewGroup2.setTranslationY(measuredHeight + i);
        a0();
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
        cm.g3(o1Var, j);
    }

    @Override
    public boolean t(Dialog dialog) {
        return false;
    }

    public final void t0(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            if (this.O0 > 0) {
                if (z) {
                    v18.e().k(v18.l1, Integer.valueOf(this.O0));
                } else {
                    v18.e().k(v18.m1, Integer.valueOf(this.O0));
                }
            }
        }
    }

    public final void u0(boolean z) {
        int i;
        this.c0 = z;
        int v0 = j6c.v0(null, j6c.m8, true);
        az0 az0Var = this.c;
        int systemUiVisibility = az0Var.getSystemUiVisibility();
        if (this.c0 && v0 == -1) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        az0Var.setSystemUiVisibility(i);
        if (this.i1 != null) {
            LaunchActivity.L1.G(true, true, true);
        }
    }

    public final void v0(View view, y56 y56Var, boolean z) {
        if ((y56Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && view.isAttachedToWindow() && view.getWidth() > 0 && this.c.isAttachedToWindow()) {
            i3b M = M();
            if (M.L) {
                return;
            }
            l3b l3bVar = this.b1;
            if (l3bVar == null) {
                l3bVar = new l3b(M, this.a1, this.K0);
                this.b1 = l3bVar;
            }
            l3b l3bVar2 = l3bVar;
            if (!l3bVar.f) {
                l3bVar.e = view;
            }
            if (!l3bVar2.f) {
                l3bVar2.n = z;
            }
            y56Var.p = new yy0(M, (byte) 0);
            M.f(l3bVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y56Var.H);
            return;
        }
        y56Var.c0();
    }

    @Override
    public final boolean w() {
        az0 az0Var = this.c;
        if (az0Var != null && az0Var.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void w0() {
        int u0;
        boolean z;
        Drawable drawable;
        int u02;
        int i = this.e1;
        az0 az0Var = this.c;
        if (i >= 0 && (drawable = this.t0) != null && this.f1 != null && drawable.getColorFilter() == this.f1 && (u02 = j6c.u0(this.e1, this.K0)) != this.d1) {
            Drawable drawable2 = this.t0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.f1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.d1 = u02;
            if (az0Var != null) {
                az0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.c1;
        if (i2 >= 0 && this.H0 < 0 && this.g1 == this.I0 && (u0 = j6c.u0(i2, this.K0)) != this.I0) {
            this.I0 = u0;
            this.g1 = u0;
            if (az0Var != null) {
                az0Var.invalidate();
            }
            if (cm.B(u0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            if (this.i1 != null) {
                cm.m3(az0Var, z);
                return;
            }
            cm.r3(this, u0, false, null);
            cm.l3(this, z);
        }
    }

    public boolean z() {
        return this.e0;
    }

    public void W() {
    }

    public void X() {
    }

    public void a0() {
    }

    public void f0() {
    }

    public void g0() {
    }

    public void h0() {
    }

    public void j0() {
    }

    public void R(Canvas canvas) {
    }

    public cod U(cod codVar) {
        return codVar;
    }

    public void V(Configuration configuration) {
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

    public jz0(Context context, boolean z) {
        this(1, (f6c) null, context, z);
    }

    public jz0(f6c f6cVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, f6cVar, context, z);
    }
}
