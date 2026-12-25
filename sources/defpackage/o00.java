package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
public abstract class o00 extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final kg4 u0 = new kg4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final f00 K;
    public final g00 L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public pxc V;
    public n00 W;
    public boolean X;
    public final e00 Y;
    public boolean Z;
    public final z6c a;
    public float a0;
    public final l00 b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public h42 d;
    public float d0;
    public final ia5 e;
    public int e0;
    public final ba f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final e00 h0;
    public boolean i0;
    public int j0;
    public int k0;
    public final Paint l0;
    public final Rect m0;
    public final byte n;
    public float n0;
    public float o0;
    public VelocityTracker p0;
    public int q0;
    public final Drawable r;
    public boolean r0;
    public final int s;
    public final int[] s0;
    public final int w;
    public y42 x;
    public AnimatorSet y;

    public o00(Context context, z6c z6cVar) {
        super(context, 2131755352);
        this.e = new ia5();
        ba baVar = new ba(new e00(this, (byte) 0));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = k93.h;
        f00 f00Var = new f00(this, new e00(this, (byte) 1), (byte) 0);
        this.K = f00Var;
        this.M = true;
        this.N = true;
        this.W = n00.j;
        this.Y = new e00(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new e00(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = z6cVar;
        Window window = getWindow();
        cn.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = y50.e(context, 2131232760);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.b5, z6cVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        l00 l00Var = new l00(this, context);
        this.b = l00Var;
        this.c = new View(context);
        l00Var.setClipChildren(false);
        l00Var.setClipToPadding(false);
        if (i >= 30) {
            l00Var.setSystemUiVisibility(1792);
        } else {
            l00Var.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 24);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(l00Var, l0Var);
        g00 g00Var = new g00(this, l00Var);
        this.L = g00Var;
        f00Var.H = g00Var;
        f00Var.I = l00Var;
        g00Var.d.add(f00Var);
        f00Var.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            rk4.g(e, false);
        }
    }

    @Override
    public void dismiss() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o00.dismiss():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.Q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.q0) {
                        if (motionEvent.getActionIndex() == 0) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        this.q0 = motionEvent.getPointerId(i3);
                    }
                } else {
                    this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                }
            } else {
                this.r0 = true;
            }
        } else {
            this.n0 = motionEvent.getRawX();
            this.o0 = motionEvent.getRawY();
            this.q0 = motionEvent.getPointerId(0);
            this.r0 = false;
            VelocityTracker velocityTracker = this.p0;
            if (velocityTracker == null) {
                this.p0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        }
        VelocityTracker velocityTracker2 = this.p0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.e0 >= 0 && motionEvent.getActionMasked() == 1) {
            l00 l00Var = this.b;
            float scaledTouchSlop = ViewConfiguration.get(l00Var.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = l00Var.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + i) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + i2 && this.e0 >= 0) {
                            this.g0 = true;
                            e00 e00Var = this.h0;
                            cn.r(e00Var);
                            cn.h3(e00Var, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i > 0 && f3 > f && f4 > f2 && !cn.n0) {
            Paint paint = this.l0;
            paint.setColor(-16777216);
            paint.setAlpha(i);
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void f() {
        cn.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(ipd ipdVar) {
        if (this.O) {
            if (Build.VERSION.SDK_INT < 30) {
                fpd fpdVar = ipdVar.a;
                int i = fpdVar.f(8).d;
                x26 g = fpdVar.g(2);
                x26 f = fpdVar.f(519);
                if (i <= Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager != null && inputMethodManager.isActive()) {
                    if (Build.VERSION.SDK_INT < 30 && this.W.g > 0 && view.getWindowToken() == this.b.getWindowToken()) {
                        boolean r = r(false);
                        if (!inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new j00(this, this.f0)) && r) {
                            t();
                            return;
                        }
                        return;
                    }
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (!this.Z) {
            if (this.O) {
                if (!this.X) {
                    g00 g00Var = this.L;
                    if (g00Var == null || g00Var.c <= 0) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean l() {
        if (!m() && o()) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (Math.min(this.j0, this.k0) >= cn.M(600.0f)) {
            return true;
        }
        return false;
    }

    public final boolean n(float f, float f2) {
        h42 h42Var = this.d;
        if (h42Var != null) {
            if (this.Q || (this.R == null && !this.S && this.H != 1)) {
                int left = h42Var.getLeft();
                int i = this.w;
                if (f >= left + i && f <= this.d.getRight() - i) {
                    float y = this.d.getY();
                    y42 y42Var = (y42) this;
                    y42Var.S();
                    if (f2 >= y + y42Var.i3.u) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        if (this.j0 > this.k0) {
            return true;
        }
        return false;
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        l00 l00Var = this.b;
        setContentView(l00Var, layoutParams);
        if (d7c.v0(null, d7c.m8, true) == -1) {
            l00Var.setSystemUiVisibility(l00Var.getSystemUiVisibility() | 8192);
        }
        this.d.setVisibility(4);
        l00Var.addView(this.d, 0, eff.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        l00Var.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        cn.m(attributes);
        attributes.preferredRefreshRate = cn.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        y42 y42Var;
        m42 m42Var;
        m42 m42Var2;
        long j;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || (((m42Var = (y42Var = (y42) this).K1) != null && !m42Var.b()) || ((m42Var2 = y42Var.L1) != null && !m42Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        x(false, true);
        if (z) {
            j = 2500;
        } else {
            j = 400;
        }
        e00 e00Var = this.h0;
        cn.r(e00Var);
        cn.h3(e00Var, j);
        if (y42Var.d == null) {
            return true;
        }
        m42 m42Var3 = y42Var.K1;
        if (m42Var3 != null && m42Var3.getImeMode() == 1) {
            y42Var.y3 = true;
            y42Var.d.requestLayout();
            return true;
        }
        y42Var.h1(false);
        return true;
    }

    public final void s() {
        this.W = n00.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        g00 g00Var = this.L;
        if (g00Var != null) {
            g00Var.c = 0;
        }
        this.X = false;
        e00 e00Var = this.Y;
        l00 l00Var = this.b;
        l00Var.removeCallbacks(e00Var);
        f00 f00Var = this.K;
        cn.r(f00Var.y);
        f00Var.s = (byte) 1;
        f00Var.w = 0;
        f00Var.x = 0;
        f00Var.K = 0;
        f00Var.J = 0;
        f00Var.r = null;
        f00Var.k(null, false);
        ((y42) this).Q0();
        if (l00Var.isAttachedToWindow()) {
            l00Var.requestApplyInsets();
        }
    }

    @Override
    public void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        super.show();
        y();
        s();
        this.Q = false;
        c();
        this.f.setAlpha(0);
        h42 h42Var = this.d;
        h42Var.setTranslationY(Math.max(h42Var.getHeight(), this.b.getHeight()));
        o1 o1Var = this.R;
        if (o1Var != null) {
            cn.r(o1Var);
        }
        this.T = 2;
        o1 o1Var2 = new o1(this, (byte) 3);
        this.R = o1Var2;
        cn.h3(o1Var2, 150L);
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            x(true, false);
            y42 y42Var = (y42) this;
            if (y42Var.d == null) {
                return;
            }
            m42 m42Var = y42Var.K1;
            if (m42Var != null && m42Var.getImeMode() == 1) {
                y42Var.y3 = true;
                y42Var.d.requestLayout();
                return;
            }
            y42Var.h1(true);
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5 = this.O;
        boolean z6 = false;
        if (z5 == z) {
            boolean z7 = this.P;
            if (z && z2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z7 == z4) {
                return;
            }
        }
        if (z5 != z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.O = z;
        if (z && z2) {
            z6 = true;
        }
        this.P = z6;
        y();
        if (z3) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.e0 >= 0) {
            this.g0 = true;
            e00 e00Var = this.h0;
            cn.r(e00Var);
            cn.h3(e00Var, 400L);
        }
        cn.I3(view);
    }

    public final void x(boolean z, boolean z2) {
        long j;
        long j2;
        Interpolator interpolator;
        float x0;
        float f;
        float f2;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        this.Z = true;
        this.a0 = this.d0;
        this.b0 = 0.0f;
        if (z2) {
            j = 32;
        } else {
            j = 0;
        }
        final long j3 = j;
        if (z2) {
            j2 = 180;
        } else if (z) {
            j2 = 200;
        } else {
            j2 = 160;
        }
        final long j4 = j2;
        if (z) {
            interpolator = t0;
        } else {
            interpolator = u0;
        }
        final Interpolator interpolator2 = interpolator;
        if (Build.VERSION.SDK_INT >= 33) {
            x0 = ValueAnimator.getDurationScale();
        } else {
            x0 = cn.x0();
        }
        float f3 = (float) (j3 + j4);
        int i = (x0 > 0.0f ? 1 : (x0 == 0.0f ? 0 : -1));
        if (i > 0) {
            f = x0;
        } else {
            f = 1.0f;
        }
        final float f4 = f3 * f;
        if (i > 0) {
            f2 = x0 * 34.0f;
        } else {
            f2 = f4;
        }
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f5 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f4, f5, j3, j4, interpolator2) {
            public final float[] b;
            public final float c;
            public final float d;
            public final byte e;
            public final short f;
            public final Interpolator g;

            {
                this.e = (int) j3;
                this.f = (int) j4;
                this.g = interpolator2;
            }

            @Override
            public final void onTimeUpdate(TimeAnimator timeAnimator3, long j5, long j6) {
                long j7 = this.e;
                long j8 = this.f;
                o00 o00Var = o00.this;
                if (o00Var.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float f6 = fArr2[0];
                float f7 = this.c;
                float min = Math.min(f7, Math.min((float) j6, this.d) + f6);
                fArr2[0] = min;
                o00Var.b0 = this.g.getInterpolation(igf.a((((min / f7) * ((float) (j7 + j8))) - ((float) j7)) / ((float) j8), 0.0f, 1.0f));
                if (fArr2[0] >= f7) {
                    o00Var.c0 = null;
                    o00Var.Z = false;
                    timeAnimator3.cancel();
                }
                o00Var.q();
            }
        });
        this.c0 = timeAnimator2;
        timeAnimator2.start();
    }

    public final void y() {
        int i;
        int i2;
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT < 30 && this.O) {
                i = 16;
            } else {
                i = 48;
            }
            boolean z = this.O;
            if (z && this.P) {
                i |= 4;
            }
            int i3 = attributes.flags;
            if (z) {
                i2 = (-131073) & i3;
            } else {
                i2 = 131072 | i3;
            }
            if (attributes.softInputMode == i && i3 == i2) {
                return;
            }
            attributes.softInputMode = i;
            attributes.flags = i2;
            window.setAttributes(attributes);
        }
    }

    public void p() {
    }
}
