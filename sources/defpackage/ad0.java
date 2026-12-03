package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.RadialProgress2;
public abstract class ad0 extends FrameLayout implements zr7 {
    public static final int G = 0;
    public xc0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final gd b;
    public final sc0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final tc0 e;
    public final rtb f;
    public final w25 h;
    public AnimatorSet n;
    public boolean r;
    public bd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public ad0(Context context, rtb rtbVar, tc0 tc0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        w25 w25Var = new w25();
        this.h = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.e = tc0Var;
        this.f = rtbVar;
        im0Var.h = new yoc(this);
        im0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 15));
        addView(view, sye.c(-1.0f, -1));
        gd gdVar = new gd((byte) 2, context, this);
        this.b = gdVar;
        addView(gdVar, sye.c(-1.0f, -1));
        sc0 sc0Var = new sc0(context, rtbVar);
        this.c = sc0Var;
        fj fjVar = znc.a;
        sc0Var.setOutlineProvider(new xnc(0, ol.M(12.0f)));
        sc0Var.setElevation(ol.M(4.0f));
        sc0Var.setClipToOutline(true);
        gdVar.addView(sc0Var, sye.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            sc0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            sc0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, rtbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        gm0 c = im0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(h0e.k(rtbVar));
        c.r(ol.M(8.0f));
        c.S.e = true;
        c.s(ol.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        gdVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(vc0 vc0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = vc0Var.i;
        if (vc0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        sc0 sc0Var = this.c;
        sc0Var.c = z;
        sc0Var.invalidate();
        this.y = vc0Var.f;
        xc0 xc0Var = this.E;
        if (xc0Var != null) {
            if (xc0Var.g) {
                xc0Var.g = false;
                xc0Var.b.n(xc0Var.a, xc0Var.e);
            }
            this.E = null;
        }
        xc0 xc0Var2 = vc0Var.j;
        if (xc0Var2 != null) {
            this.E = xc0Var2;
            zc0 zc0Var = new zc0(this, vc0Var, (byte) 0);
            if (!xc0Var2.g) {
                xc0Var2.g = true;
                xc0Var2.f = zc0Var;
                xc0Var2.b.a(xc0Var2.a, xc0Var2.e);
                xc0Var2.a();
            }
        }
        int i = xgc.t0;
        cr5 cr5Var = vc0Var.c;
        String str = vc0Var.e;
        cr5 cr5Var2 = vc0Var.a;
        cr5 cr5Var3 = vc0Var.b;
        String str2 = vc0Var.d;
        BitmapDrawable bitmapDrawable = vc0Var.g;
        Object obj = vc0Var.h;
        af0 af0Var = (af0) sc0Var.d;
        af0Var.getImageReceiver().d = i;
        af0Var.getImageReceiver().Y(cr5Var, str, cr5Var2, null, cr5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        af0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            bd0[] bd0VarArr = this.s;
            if (i2 < bd0VarArr.length) {
                bd0 bd0Var = bd0VarArr[i2];
                String M0 = of6.M0(bd0Var.b, bd0Var.a);
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i2 == this.s.length - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                a8 c = r7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, bd0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, bd0Var, (byte) 23));
                i2++;
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                b(true);
                return;
            }
        }
    }

    public final void b(final boolean z) {
        TimeInterpolator timeInterpolator;
        long j;
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (z) {
            timeInterpolator = this.a;
        } else {
            timeInterpolator = j63.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ad0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ad0 ad0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ad0Var.d;
                        gd gdVar = ad0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = yze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        gdVar.setScaleX(f);
                        gdVar.setScaleY(f);
                        gdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ad0Var.c.setTranslationY(ol.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-ol.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ad0Var.w.setAlpha(floatValue2);
                        ad0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ad0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ad0 ad0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ad0Var.d;
                        gd gdVar = ad0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = yze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        gdVar.setScaleX(f);
                        gdVar.setScaleY(f);
                        gdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ad0Var.c.setTranslationY(ol.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-ol.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ad0Var.w.setAlpha(floatValue2);
                        ad0Var.invalidate();
                        return;
                }
            }
        });
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        if (z) {
            j = 190;
        } else {
            j = 150;
        }
        animatorSet2.setDuration(j);
        this.n.playTogether(ofFloat, ofFloat2);
        this.n.addListener(new y7((byte) 4, this, z));
        this.n.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sc0 sc0Var = this.c;
        boolean z = sc0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) sc0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == ds7.Y1) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == ds7.X1 && TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.o(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
            }
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
            b(false);
            return true;
        } else {
            return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(xgc.t0).b(this, ds7.Y1);
        ds7.f(xgc.t0).b(this, ds7.X1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(xgc.t0).n(this, ds7.Y1);
        ds7.f(xgc.t0).n(this, ds7.X1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            ol.d3(new e00(this, (byte) 7));
        }
        rl0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
