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
public abstract class gd0 extends FrameLayout implements ut7 {
    public static final int G = 0;
    public dd0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final ld b;
    public final yc0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final zc0 e;
    public final nvb f;
    public final m35 h;
    public AnimatorSet n;
    public boolean r;
    public hd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public gd0(Context context, nvb nvbVar, zc0 zc0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        m35 m35Var = new m35();
        this.h = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.e = zc0Var;
        this.f = nvbVar;
        nm0Var.h = new wqc(this);
        nm0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 15));
        addView(view, n0f.c(-1.0f, -1));
        ld ldVar = new ld((byte) 2, context, this);
        this.b = ldVar;
        addView(ldVar, n0f.c(-1.0f, -1));
        yc0 yc0Var = new yc0(context, nvbVar);
        this.c = yc0Var;
        mj mjVar = wpc.a;
        yc0Var.setOutlineProvider(new upc(0, ul.M(12.0f)));
        yc0Var.setElevation(ul.M(4.0f));
        yc0Var.setClipToOutline(true);
        ldVar.addView(yc0Var, n0f.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            yc0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            yc0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232588, 0, nvbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        lm0 c = nm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(c2e.k(nvbVar));
        c.r(ul.M(8.0f));
        c.T.e = true;
        c.s(ul.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        ldVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(bd0 bd0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = bd0Var.i;
        if (bd0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        yc0 yc0Var = this.c;
        yc0Var.c = z;
        yc0Var.invalidate();
        this.y = bd0Var.f;
        dd0 dd0Var = this.E;
        if (dd0Var != null) {
            if (dd0Var.g) {
                dd0Var.g = false;
                dd0Var.b.n(dd0Var.a, dd0Var.e);
            }
            this.E = null;
        }
        dd0 dd0Var2 = bd0Var.j;
        if (dd0Var2 != null) {
            this.E = dd0Var2;
            fd0 fd0Var = new fd0(this, bd0Var, (byte) 0);
            if (!dd0Var2.g) {
                dd0Var2.g = true;
                dd0Var2.f = fd0Var;
                dd0Var2.b.a(dd0Var2.a, dd0Var2.e);
                dd0Var2.a();
            }
        }
        int i = uic.t0;
        sr5 sr5Var = bd0Var.c;
        String str = bd0Var.e;
        sr5 sr5Var2 = bd0Var.a;
        sr5 sr5Var3 = bd0Var.b;
        String str2 = bd0Var.d;
        BitmapDrawable bitmapDrawable = bd0Var.g;
        Object obj = bd0Var.h;
        gf0 gf0Var = (gf0) yc0Var.d;
        gf0Var.getImageReceiver().d = i;
        gf0Var.getImageReceiver().Y(sr5Var, str, sr5Var2, null, sr5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        gf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            hd0[] hd0VarArr = this.s;
            if (i2 < hd0VarArr.length) {
                hd0 hd0Var = hd0VarArr[i2];
                String M0 = fg6.M0(hd0Var.b, hd0Var.a);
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
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, hd0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, hd0Var, (byte) 23));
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
            timeInterpolator = n63.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final gd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                gd0 gd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gd0Var.d;
                        ld ldVar = gd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = t1f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ldVar.setScaleX(f);
                        ldVar.setScaleY(f);
                        ldVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        gd0Var.c.setTranslationY(ul.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-ul.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        gd0Var.w.setAlpha(floatValue2);
                        gd0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final gd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                gd0 gd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gd0Var.d;
                        ld ldVar = gd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = t1f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ldVar.setScaleX(f);
                        ldVar.setScaleY(f);
                        ldVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        gd0Var.c.setTranslationY(ul.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-ul.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        gd0Var.w.setAlpha(floatValue2);
                        gd0Var.invalidate();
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
        this.n.addListener(new a8((byte) 4, this, z));
        this.n.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yc0 yc0Var = this.c;
        boolean z = yc0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) yc0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == yt7.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == yt7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        yt7.f(uic.t0).b(this, yt7.a2);
        yt7.f(uic.t0).b(this, yt7.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(uic.t0).n(this, yt7.a2);
        yt7.f(uic.t0).n(this, yt7.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            ul.e3(new k00(this, (byte) 7));
        }
        yl0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
