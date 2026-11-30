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
public abstract class dc0 extends FrameLayout implements hq7 {
    public static final int G = 0;
    public ac0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final zc b;
    public final vb0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final wb0 e;
    public final trb f;
    public final f15 h;
    public AnimatorSet n;
    public boolean r;
    public ec0[] s;
    public final View w;
    public boolean x;
    public String y;

    public dc0(Context context, trb trbVar, wb0 wb0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        f15 f15Var = new f15();
        this.h = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.e = wb0Var;
        this.f = trbVar;
        ll0Var.h = new xmc(this);
        ll0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 15));
        addView(view, rwe.c(-1.0f, -1));
        zc zcVar = new zc((byte) 2, context, this);
        this.b = zcVar;
        addView(zcVar, rwe.c(-1.0f, -1));
        vb0 vb0Var = new vb0(context, trbVar);
        this.c = vb0Var;
        yi yiVar = xlc.a;
        vb0Var.setOutlineProvider(new vlc(0, hl.M(12.0f)));
        vb0Var.setElevation(hl.M(4.0f));
        vb0Var.setClipToOutline(true);
        zcVar.addView(vb0Var, rwe.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            vb0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            vb0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 0, trbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        jl0 c = ll0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(cyd.k(trbVar));
        c.r(hl.M(8.0f));
        c.S.e = true;
        c.s(hl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        zcVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(yb0 yb0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = yb0Var.i;
        if (yb0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        vb0 vb0Var = this.c;
        vb0Var.c = z;
        vb0Var.invalidate();
        this.y = yb0Var.f;
        ac0 ac0Var = this.E;
        if (ac0Var != null) {
            if (ac0Var.g) {
                ac0Var.g = false;
                ac0Var.b.n(ac0Var.a, ac0Var.e);
            }
            this.E = null;
        }
        ac0 ac0Var2 = yb0Var.j;
        if (ac0Var2 != null) {
            this.E = ac0Var2;
            cc0 cc0Var = new cc0(this, yb0Var, (byte) 0);
            if (!ac0Var2.g) {
                ac0Var2.g = true;
                ac0Var2.f = cc0Var;
                ac0Var2.b.a(ac0Var2.a, ac0Var2.e);
                ac0Var2.a();
            }
        }
        int i = wec.t0;
        mp5 mp5Var = yb0Var.c;
        String str = yb0Var.e;
        mp5 mp5Var2 = yb0Var.a;
        mp5 mp5Var3 = yb0Var.b;
        String str2 = yb0Var.d;
        BitmapDrawable bitmapDrawable = yb0Var.g;
        Object obj = yb0Var.h;
        de0 de0Var = (de0) vb0Var.d;
        de0Var.getImageReceiver().d = i;
        de0Var.getImageReceiver().Y(mp5Var, str, mp5Var2, null, mp5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        de0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            ec0[] ec0VarArr = this.s;
            if (i2 < ec0VarArr.length) {
                ec0 ec0Var = ec0VarArr[i2];
                String M0 = xd6.M0(ec0Var.b, ec0Var.a);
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
                a8 c = r7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, ec0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, ec0Var, (byte) 23));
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
            timeInterpolator = v43.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final dc0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                dc0 dc0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dc0Var.d;
                        zc zcVar = dc0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = xxe.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        zcVar.setScaleX(f);
                        zcVar.setScaleY(f);
                        zcVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        dc0Var.c.setTranslationY(hl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-hl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        dc0Var.w.setAlpha(floatValue2);
                        dc0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final dc0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                dc0 dc0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dc0Var.d;
                        zc zcVar = dc0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = xxe.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        zcVar.setScaleX(f);
                        zcVar.setScaleY(f);
                        zcVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        dc0Var.c.setTranslationY(hl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-hl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        dc0Var.w.setAlpha(floatValue2);
                        dc0Var.invalidate();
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
        vb0 vb0Var = this.c;
        boolean z = vb0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) vb0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == lq7.Y1) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == lq7.X1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        lq7.f(wec.t0).b(this, lq7.Y1);
        lq7.f(wec.t0).b(this, lq7.X1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(wec.t0).n(this, lq7.Y1);
        lq7.f(wec.t0).n(this, lq7.X1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            hl.d3(new oz(this, (byte) 5));
        }
        uk0.c(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
