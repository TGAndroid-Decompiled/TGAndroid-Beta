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
public abstract class ld0 extends FrameLayout implements nu7 {
    public static final int G = 0;
    public id0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final jd b;
    public final dd0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final ed0 e;
    public final ewb f;
    public final r45 h;
    public AnimatorSet n;
    public boolean r;
    public md0[] s;
    public final View w;
    public boolean x;
    public String y;

    public ld0(Context context, ewb ewbVar, ed0 ed0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        r45 r45Var = new r45();
        this.h = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.e = ed0Var;
        this.f = ewbVar;
        tm0Var.h = new frc(this);
        tm0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 16));
        addView(view, b1f.c(-1.0f, -1));
        jd jdVar = new jd((byte) 2, context, this);
        this.b = jdVar;
        addView(jdVar, b1f.c(-1.0f, -1));
        dd0 dd0Var = new dd0(context, ewbVar);
        this.c = dd0Var;
        rj rjVar = gqc.a;
        dd0Var.setOutlineProvider(new eqc(0, am.M(12.0f)));
        dd0Var.setElevation(am.M(4.0f));
        dd0Var.setClipToOutline(true);
        jdVar.addView(dd0Var, b1f.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            dd0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            dd0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 0, ewbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        rm0 c = tm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(o2e.k(ewbVar));
        c.r(am.M(8.0f));
        c.T.e = true;
        c.s(am.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        jdVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(gd0 gd0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = gd0Var.i;
        if (gd0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        dd0 dd0Var = this.c;
        dd0Var.c = z;
        dd0Var.invalidate();
        this.y = gd0Var.f;
        id0 id0Var = this.E;
        if (id0Var != null) {
            if (id0Var.g) {
                id0Var.g = false;
                id0Var.b.n(id0Var.a, id0Var.e);
            }
            this.E = null;
        }
        id0 id0Var2 = gd0Var.j;
        if (id0Var2 != null) {
            this.E = id0Var2;
            kd0 kd0Var = new kd0(this, gd0Var, (byte) 0);
            if (!id0Var2.g) {
                id0Var2.g = true;
                id0Var2.f = kd0Var;
                id0Var2.b.a(id0Var2.a, id0Var2.e);
                id0Var2.a();
            }
        }
        int i = djc.t0;
        vs5 vs5Var = gd0Var.c;
        String str = gd0Var.e;
        vs5 vs5Var2 = gd0Var.a;
        vs5 vs5Var3 = gd0Var.b;
        String str2 = gd0Var.d;
        BitmapDrawable bitmapDrawable = gd0Var.g;
        Object obj = gd0Var.h;
        lf0 lf0Var = (lf0) dd0Var.d;
        lf0Var.getImageReceiver().d = i;
        lf0Var.getImageReceiver().Y(vs5Var, str, vs5Var2, null, vs5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        lf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            md0[] md0VarArr = this.s;
            if (i2 < md0VarArr.length) {
                md0 md0Var = md0VarArr[i2];
                String M0 = jh6.M0(md0Var.b, md0Var.a);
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
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, md0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, md0Var, (byte) 23));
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
            timeInterpolator = r63.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ld0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ld0 ld0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ld0Var.d;
                        jd jdVar = ld0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = i2f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        jdVar.setScaleX(f);
                        jdVar.setScaleY(f);
                        jdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ld0Var.c.setTranslationY(am.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-am.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ld0Var.w.setAlpha(floatValue2);
                        ld0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final ld0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                ld0 ld0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ld0Var.d;
                        jd jdVar = ld0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = i2f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        jdVar.setScaleX(f);
                        jdVar.setScaleY(f);
                        jdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        ld0Var.c.setTranslationY(am.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-am.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        ld0Var.w.setAlpha(floatValue2);
                        ld0Var.invalidate();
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
        dd0 dd0Var = this.c;
        boolean z = dd0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) dd0Var.e;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == ru7.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.o(true, 1.0f);
                }
            } else if (i == ru7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        ru7.f(djc.t0).b(this, ru7.a2);
        ru7.f(djc.t0).b(this, ru7.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(djc.t0).n(this, ru7.a2);
        ru7.f(djc.t0).n(this, ru7.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            am.f3(new tz(this, (byte) 8));
        }
        em0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
