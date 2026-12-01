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
public abstract class nc0 extends FrameLayout implements jr7 {
    public static final int G = 0;
    public kc0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final yc b;
    public final fc0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final gc0 e;
    public final ysb f;
    public final d25 h;
    public AnimatorSet n;
    public boolean r;
    public oc0[] s;
    public final View w;
    public boolean x;
    public String y;

    public nc0(Context context, ysb ysbVar, gc0 gc0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        d25 d25Var = new d25();
        this.h = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.e = gc0Var;
        this.f = ysbVar;
        wl0Var.h = new aoc(this);
        wl0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 15));
        addView(view, uxe.c(-1.0f, -1));
        yc ycVar = new yc((byte) 2, context, this);
        this.b = ycVar;
        addView(ycVar, uxe.c(-1.0f, -1));
        fc0 fc0Var = new fc0(context, ysbVar);
        this.c = fc0Var;
        xi xiVar = bnc.a;
        fc0Var.setOutlineProvider(new zmc(0, gl.M(12.0f)));
        fc0Var.setElevation(gl.M(4.0f));
        fc0Var.setClipToOutline(true);
        ycVar.addView(fc0Var, uxe.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            fc0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            fc0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 0, ysbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ul0 c = wl0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(hzd.k(ysbVar));
        c.r(gl.M(8.0f));
        c.S.e = true;
        c.s(gl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        ycVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, uxe.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(ic0 ic0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = ic0Var.i;
        if (ic0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        fc0 fc0Var = this.c;
        fc0Var.c = z;
        fc0Var.invalidate();
        this.y = ic0Var.f;
        kc0 kc0Var = this.E;
        if (kc0Var != null) {
            if (kc0Var.g) {
                kc0Var.g = false;
                kc0Var.b.n(kc0Var.a, kc0Var.e);
            }
            this.E = null;
        }
        kc0 kc0Var2 = ic0Var.j;
        if (kc0Var2 != null) {
            this.E = kc0Var2;
            mc0 mc0Var = new mc0(this, ic0Var, (byte) 0);
            if (!kc0Var2.g) {
                kc0Var2.g = true;
                kc0Var2.f = mc0Var;
                kc0Var2.b.a(kc0Var2.a, kc0Var2.e);
                kc0Var2.a();
            }
        }
        int i = bgc.t0;
        jq5 jq5Var = ic0Var.c;
        String str = ic0Var.e;
        jq5 jq5Var2 = ic0Var.a;
        jq5 jq5Var3 = ic0Var.b;
        String str2 = ic0Var.d;
        BitmapDrawable bitmapDrawable = ic0Var.g;
        Object obj = ic0Var.h;
        ne0 ne0Var = (ne0) fc0Var.d;
        ne0Var.getImageReceiver().d = i;
        ne0Var.getImageReceiver().Y(jq5Var, str, jq5Var2, null, jq5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        ne0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            oc0[] oc0VarArr = this.s;
            if (i2 < oc0VarArr.length) {
                oc0 oc0Var = oc0VarArr[i2];
                String M0 = ve6.M0(oc0Var.b, oc0Var.a);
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
                a8 c = r7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, oc0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, oc0Var, (byte) 23));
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
            timeInterpolator = q53.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final nc0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                nc0 nc0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nc0Var.d;
                        yc ycVar = nc0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = aze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ycVar.setScaleX(f);
                        ycVar.setScaleY(f);
                        ycVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        nc0Var.c.setTranslationY(gl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-gl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        nc0Var.w.setAlpha(floatValue2);
                        nc0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final nc0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                nc0 nc0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nc0Var.d;
                        yc ycVar = nc0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = aze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ycVar.setScaleX(f);
                        ycVar.setScaleY(f);
                        ycVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        nc0Var.c.setTranslationY(gl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-gl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        nc0Var.w.setAlpha(floatValue2);
                        nc0Var.invalidate();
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
        fc0 fc0Var = this.c;
        boolean z = fc0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) fc0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == nr7.Y1) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == nr7.X1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        nr7.f(bgc.t0).b(this, nr7.Y1);
        nr7.f(bgc.t0).b(this, nr7.X1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(bgc.t0).n(this, nr7.Y1);
        nr7.f(bgc.t0).n(this, nr7.X1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            gl.d3(new rz(this, (byte) 7));
        }
        fl0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
