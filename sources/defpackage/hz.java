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
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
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
import org.telegram.messenger.a;
public abstract class hz extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final sb4 r0 = new sb4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final zy H;
    public final az I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public dnc S;
    public gz T;
    public boolean U;
    public final yy V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final rxb a;
    public float a0;
    public final ez b;
    public int b0;
    public final View c;
    public int c0;
    public k22 d;
    public boolean d0;
    public final j45 e;
    public final yy e0;
    public final ba f;
    public boolean f0;
    public int g0;
    public final boolean h;
    public int h0;
    public final Paint i0;
    public final Rect j0;
    public float k0;
    public float l0;
    public VelocityTracker m0;
    public final byte n;
    public int n0;
    public boolean o0;
    public final int[] p0;
    public final Drawable r;
    public final int s;
    public final int w;
    public b32 x;
    public AnimatorSet y;

    public hz(Context context, rxb rxbVar) {
        super(context, 2131755352);
        this.e = new j45();
        ba baVar = new ba(new yy(this, (byte) 0));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.F = f73.h;
        zy zyVar = new zy(this, new yy(this, (byte) 1), (byte) 0);
        this.H = zyVar;
        this.J = true;
        this.K = true;
        this.T = gz.j;
        this.V = new yy(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new yy(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = rxbVar;
        Window window = getWindow();
        bm.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = o40.e(context, 2131232755);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.b5, rxbVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        ez ezVar = new ez(this, context);
        this.b = ezVar;
        this.c = new View(context);
        ezVar.setClipChildren(false);
        ezVar.setClipToPadding(false);
        if (i >= 30) {
            ezVar.setSystemUiVisibility(1792);
        } else {
            ezVar.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 22);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(ezVar, m0Var);
        az azVar = new az(this, ezVar);
        this.I = azVar;
        zyVar.E = azVar;
        zyVar.F = ezVar;
        azVar.d.add(zyVar);
        zyVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            zf4.g(e, false);
        }
    }

    @Override
    public void dismiss() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz.dismiss():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.N) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.n0) {
                        if (motionEvent.getActionIndex() == 0) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        this.n0 = motionEvent.getPointerId(i3);
                    }
                } else {
                    this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                }
            } else {
                this.o0 = true;
            }
        } else {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.n0 = motionEvent.getPointerId(0);
            this.o0 = false;
            VelocityTracker velocityTracker = this.m0;
            if (velocityTracker == null) {
                this.m0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        }
        VelocityTracker velocityTracker2 = this.m0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.b0 >= 0 && motionEvent.getActionMasked() == 1) {
            ez ezVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(ezVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = ezVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + i) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + i2 && this.b0 >= 0) {
                            this.d0 = true;
                            yy yyVar = this.e0;
                            bm.r(yyVar);
                            bm.g3(yyVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i > 0 && f3 > f && f4 > f2 && !bm.n0) {
            Paint paint = this.i0;
            paint.setColor(-16777216);
            paint.setAlpha(i);
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void f() {
        bm.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(edd eddVar) {
        if (this.L) {
            if (Build.VERSION.SDK_INT < 30) {
                bdd bddVar = eddVar.a;
                int i = bddVar.f(8).d;
                sw5 g = bddVar.g(2);
                sw5 f = bddVar.f(519);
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
                    if (Build.VERSION.SDK_INT < 30 && this.T.g > 0 && view.getWindowToken() == this.b.getWindowToken()) {
                        boolean r = r(false);
                        if (!inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new cz(this, this.c0)) && r) {
                            t();
                            return;
                        }
                        return;
                    }
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (!this.W) {
            if (this.L) {
                if (!this.U) {
                    az azVar = this.I;
                    if (azVar == null || azVar.c <= 0) {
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
        if (Math.min(this.g0, this.h0) >= bm.M(600.0f)) {
            return true;
        }
        return false;
    }

    public final boolean n(float f, float f2) {
        k22 k22Var = this.d;
        if (k22Var != null) {
            if (this.N || (this.O == null && !this.P && this.E != 1)) {
                int left = k22Var.getLeft();
                int i = this.w;
                if (f >= left + i && f <= this.d.getRight() - i) {
                    float y = this.d.getY();
                    b32 b32Var = (b32) this;
                    b32Var.T();
                    if (f2 >= y + b32Var.f3.u) {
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
        if (this.g0 > this.h0) {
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
        ez ezVar = this.b;
        setContentView(ezVar, layoutParams);
        if (vxb.v0(null, vxb.m8, true) == -1) {
            ezVar.setSystemUiVisibility(ezVar.getSystemUiVisibility() | 8192);
        }
        this.d.setVisibility(4);
        ezVar.addView(this.d, 0, x2f.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        ezVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        bm.m(attributes);
        attributes.preferredRefreshRate = bm.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        b32 b32Var;
        p22 p22Var;
        p22 p22Var2;
        long j;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || (((p22Var = (b32Var = (b32) this).H1) != null && !p22Var.b()) || ((p22Var2 = b32Var.I1) != null && !p22Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        x(false, true);
        if (z) {
            j = 2500;
        } else {
            j = 400;
        }
        yy yyVar = this.e0;
        bm.r(yyVar);
        bm.g3(yyVar, j);
        if (b32Var.d == null) {
            return true;
        }
        p22 p22Var3 = b32Var.H1;
        if (p22Var3 != null && p22Var3.getImeMode() == 1) {
            b32Var.v3 = true;
            b32Var.d.requestLayout();
            return true;
        }
        b32Var.h1(false);
        return true;
    }

    public final void s() {
        this.T = gz.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        az azVar = this.I;
        if (azVar != null) {
            azVar.c = 0;
        }
        this.U = false;
        yy yyVar = this.V;
        ez ezVar = this.b;
        ezVar.removeCallbacks(yyVar);
        zy zyVar = this.H;
        bm.r(zyVar.y);
        zyVar.s = (byte) 1;
        zyVar.w = 0;
        zyVar.x = 0;
        zyVar.H = 0;
        zyVar.G = 0;
        zyVar.r = null;
        zyVar.k(null, false);
        ((b32) this).Q0();
        if (ezVar.isAttachedToWindow()) {
            ezVar.requestApplyInsets();
        }
    }

    @Override
    public void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        super.show();
        y();
        s();
        this.N = false;
        c();
        this.f.setAlpha(0);
        k22 k22Var = this.d;
        k22Var.setTranslationY(Math.max(k22Var.getHeight(), this.b.getHeight()));
        p1 p1Var = this.O;
        if (p1Var != null) {
            bm.r(p1Var);
        }
        this.Q = 2;
        p1 p1Var2 = new p1(this, (byte) 3);
        this.O = p1Var2;
        bm.g3(p1Var2, 150L);
    }

    public final void t() {
        if (this.b0 >= 0) {
            f();
            x(true, false);
            b32 b32Var = (b32) this;
            if (b32Var.d == null) {
                return;
            }
            p22 p22Var = b32Var.H1;
            if (p22Var != null && p22Var.getImeMode() == 1) {
                b32Var.v3 = true;
                b32Var.d.requestLayout();
                return;
            }
            b32Var.h1(true);
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5 = this.L;
        boolean z6 = false;
        if (z5 == z) {
            boolean z7 = this.M;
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
        this.L = z;
        if (z && z2) {
            z6 = true;
        }
        this.M = z6;
        y();
        if (z3) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.b0 >= 0) {
            this.d0 = true;
            yy yyVar = this.e0;
            bm.r(yyVar);
            bm.g3(yyVar, 400L);
        }
        bm.H3(view);
    }

    public final void x(boolean z, boolean z2) {
        long j;
        long j2;
        Interpolator interpolator;
        float f;
        float f2;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        this.W = true;
        this.X = this.a0;
        this.Y = 0.0f;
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
            interpolator = q0;
        } else {
            interpolator = r0;
        }
        final Interpolator interpolator2 = interpolator;
        float f3 = 1.0f;
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = bm.a;
            try {
                f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
            } catch (Exception unused) {
                f = 1.0f;
            }
        }
        float f4 = (float) (j3 + j4);
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0) {
            f3 = f;
        }
        final float f5 = f4 * f3;
        if (i > 0) {
            f2 = f * 34.0f;
        } else {
            f2 = f5;
        }
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f6 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f5, f6, j3, j4, interpolator2) {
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
                hz hzVar = hz.this;
                if (hzVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float f7 = fArr2[0];
                float f8 = this.c;
                float min = Math.min(f8, Math.min((float) j6, this.d) + f7);
                fArr2[0] = min;
                hzVar.Y = this.g.getInterpolation(c4f.a((((min / f8) * ((float) (j7 + j8))) - ((float) j7)) / ((float) j8), 0.0f, 1.0f));
                if (fArr2[0] >= f8) {
                    hzVar.Z = null;
                    hzVar.W = false;
                    timeAnimator3.cancel();
                }
                hzVar.q();
            }
        });
        this.Z = timeAnimator2;
        timeAnimator2.start();
    }

    public final void y() {
        int i;
        int i2;
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT < 30 && this.L) {
                i = 16;
            } else {
                i = 48;
            }
            boolean z = this.L;
            if (z && this.M) {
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
