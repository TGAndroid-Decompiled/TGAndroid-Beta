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
public abstract class dd0 extends FrameLayout implements kp7 {
    public static final int G = 0;
    public ad0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final zd b;
    public final vc0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final wc0 e;
    public final wqb f;
    public final g15 h;
    public AnimatorSet n;
    public boolean r;
    public ed0[] s;
    public final View w;
    public boolean x;
    public String y;

    public dd0(Context context, wqb wqbVar, wc0 wc0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        g15 g15Var = new g15();
        this.h = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.e = wc0Var;
        this.f = wqbVar;
        lm0Var.h = new amc(this);
        lm0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 16));
        addView(view, dve.c(-1.0f, -1));
        zd zdVar = new zd((byte) 2, context, this);
        this.b = zdVar;
        addView(zdVar, dve.c(-1.0f, -1));
        vc0 vc0Var = new vc0(context, wqbVar);
        this.c = vc0Var;
        yj yjVar = blc.a;
        vc0Var.setOutlineProvider(new zkc(0, hm.L(12.0f)));
        vc0Var.setElevation(hm.L(4.0f));
        vc0Var.setClipToOutline(true);
        zdVar.addView(vc0Var, dve.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            vc0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            vc0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232581, 0, wqbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        jm0 c = lm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(swd.k(wqbVar));
        c.r(hm.L(8.0f));
        c.S.e = true;
        c.s(hm.L(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        zdVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(yc0 yc0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = yc0Var.i;
        if (yc0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        vc0 vc0Var = this.c;
        vc0Var.c = z;
        vc0Var.invalidate();
        this.y = yc0Var.f;
        ad0 ad0Var = this.E;
        if (ad0Var != null) {
            if (ad0Var.g) {
                ad0Var.g = false;
                ad0Var.b.n(ad0Var.a, ad0Var.e);
            }
            this.E = null;
        }
        ad0 ad0Var2 = yc0Var.j;
        if (ad0Var2 != null) {
            this.E = ad0Var2;
            cd0 cd0Var = new cd0(this, yc0Var, (byte) 0);
            if (!ad0Var2.g) {
                ad0Var2.g = true;
                ad0Var2.f = cd0Var;
                ad0Var2.b.a(ad0Var2.a, ad0Var2.e);
                ad0Var2.a();
            }
        }
        int i = aec.t0;
        ep5 ep5Var = yc0Var.c;
        String str = yc0Var.e;
        ep5 ep5Var2 = yc0Var.a;
        ep5 ep5Var3 = yc0Var.b;
        String str2 = yc0Var.d;
        BitmapDrawable bitmapDrawable = yc0Var.g;
        Object obj = yc0Var.h;
        df0 df0Var = (df0) vc0Var.d;
        df0Var.getImageReceiver().d = i;
        df0Var.getImageReceiver().Y(ep5Var, str, ep5Var2, null, ep5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        df0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            ed0[] ed0VarArr = this.s;
            if (i2 < ed0VarArr.length) {
                ed0 ed0Var = ed0VarArr[i2];
                String M0 = nd6.M0(ed0Var.b, ed0Var.a);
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
                a8 c = r7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, ed0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, ed0Var, (byte) 23));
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
            timeInterpolator = r53.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final dd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                dd0 dd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dd0Var.d;
                        zd zdVar = dd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = owe.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        zdVar.setScaleX(f);
                        zdVar.setScaleY(f);
                        zdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        dd0Var.c.setTranslationY(hm.L(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-hm.L(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        dd0Var.w.setAlpha(floatValue2);
                        dd0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final dd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                dd0 dd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dd0Var.d;
                        zd zdVar = dd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = owe.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        zdVar.setScaleX(f);
                        zdVar.setScaleY(f);
                        zdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        dd0Var.c.setTranslationY(hm.L(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-hm.L(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        dd0Var.w.setAlpha(floatValue2);
                        dd0Var.invalidate();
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
        vc0 vc0Var = this.c;
        boolean z = vc0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) vc0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == op7.Y1) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == op7.X1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        op7.f(aec.t0).b(this, op7.Y1);
        op7.f(aec.t0).b(this, op7.X1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(aec.t0).n(this, op7.Y1);
        op7.f(aec.t0).n(this, op7.X1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            hm.c3(new f00(this, (byte) 7));
        }
        ul0.c(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
