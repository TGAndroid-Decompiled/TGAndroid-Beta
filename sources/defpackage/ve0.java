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
public abstract class ve0 extends FrameLayout implements a38 {
    public static final int J = 0;
    public se0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final me b;
    public final ne0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final oe0 e;
    public final krd f;
    public final ab5 h;
    public AnimatorSet n;
    public boolean r;
    public we0[] s;
    public final View w;
    public boolean x;
    public String y;

    public ve0(Context context, krd krdVar, oe0 oe0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        ab5 ab5Var = new ab5();
        this.h = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.e = oe0Var;
        this.f = krdVar;
        go0Var.h = new ipe(this);
        go0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 17));
        addView(view, tzg.c(-1.0f, -1));
        me meVar = new me((byte) 2, context, this);
        this.b = meVar;
        addView(meVar, tzg.c(-1.0f, -1));
        ne0 ne0Var = new ne0(context, krdVar);
        this.c = ne0Var;
        sk skVar = joe.a;
        ne0Var.setOutlineProvider(new hoe(0, an.M(12.0f)));
        ne0Var.setElevation(an.M(4.0f));
        ne0Var.setClipToOutline(true);
        meVar.addView(ne0Var, tzg.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            ne0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            ne0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, krdVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        eo0 c = go0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(r1g.k(krdVar));
        c.r(an.M(8.0f));
        c.V.e = true;
        c.s(an.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        meVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(qe0 qe0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = qe0Var.i;
        if (qe0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        ne0 ne0Var = this.c;
        ne0Var.c = z;
        ne0Var.invalidate();
        this.y = qe0Var.f;
        se0 se0Var = this.H;
        if (se0Var != null) {
            if (se0Var.g) {
                se0Var.g = false;
                se0Var.b.n(se0Var.a, se0Var.e);
            }
            this.H = null;
        }
        se0 se0Var2 = qe0Var.j;
        if (se0Var2 != null) {
            this.H = se0Var2;
            ue0 ue0Var = new ue0(this, qe0Var, (byte) 0);
            if (!se0Var2.g) {
                se0Var2.g = true;
                se0Var2.f = ue0Var;
                se0Var2.b.a(se0Var2.a, se0Var2.e);
                se0Var2.a();
            }
        }
        int i = mfe.w0;
        oz5 oz5Var = qe0Var.c;
        String str = qe0Var.e;
        oz5 oz5Var2 = qe0Var.a;
        oz5 oz5Var3 = qe0Var.b;
        String str2 = qe0Var.d;
        BitmapDrawable bitmapDrawable = qe0Var.g;
        Object obj = qe0Var.h;
        vg0 vg0Var = ne0Var.a;
        vg0Var.getImageReceiver().d = i;
        vg0Var.getImageReceiver().X(oz5Var, str, oz5Var2, null, oz5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        vg0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            we0[] we0VarArr = this.s;
            if (i2 < we0VarArr.length) {
                we0 we0Var = we0VarArr[i2];
                String M0 = qo6.M0(we0Var.b, we0Var.a);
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
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, we0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new s(this, we0Var, (byte) 23));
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
            timeInterpolator = d93.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ve0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ve0 ve0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ve0Var.d;
                        me meVar = ve0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = x0h.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        meVar.setScaleX(f);
                        meVar.setScaleY(f);
                        meVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ve0Var.c.setTranslationY(an.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-an.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ve0Var.w.setAlpha(floatValue2);
                        ve0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ve0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ve0 ve0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ve0Var.d;
                        me meVar = ve0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = x0h.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        meVar.setScaleX(f);
                        meVar.setScaleY(f);
                        meVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ve0Var.c.setTranslationY(an.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-an.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ve0Var.w.setAlpha(floatValue2);
                        ve0Var.invalidate();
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
        ne0 ne0Var = this.c;
        boolean z = ne0Var.c;
        RadialProgress2 radialProgress2 = ne0Var.b;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == e38.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.n(true, 1.0f);
                }
            } else if (i == e38.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.n(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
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
        e38.f(mfe.w0).b(this, e38.a2);
        e38.f(mfe.w0).b(this, e38.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(mfe.w0).n(this, e38.a2);
        e38.f(mfe.w0).n(this, e38.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            an.h3(new f00(this, (byte) 10));
        }
        rn0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
