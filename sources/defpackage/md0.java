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
public abstract class md0 extends FrameLayout implements tw7 {
    public static final int G = 0;
    public jd0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final kd b;
    public final ed0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final fd0 e;
    public final k0c f;
    public final t55 h;
    public AnimatorSet n;
    public boolean r;
    public nd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public md0(Context context, k0c k0cVar, fd0 fd0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        t55 t55Var = new t55();
        this.h = t55Var;
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.e = fd0Var;
        this.f = k0cVar;
        sm0Var.h = new rwc(this);
        sm0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 16));
        addView(view, n6f.c(-1.0f, -1));
        kd kdVar = new kd((byte) 2, context, this);
        this.b = kdVar;
        addView(kdVar, n6f.c(-1.0f, -1));
        ed0 ed0Var = new ed0(context, k0cVar);
        this.c = ed0Var;
        sj sjVar = svc.a;
        ed0Var.setOutlineProvider(new qvc(0, bm.M(12.0f)));
        ed0Var.setElevation(bm.M(4.0f));
        ed0Var.setClipToOutline(true);
        kdVar.addView(ed0Var, n6f.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            ed0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            ed0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 0, k0cVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        qm0 c = sm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(v7e.k(k0cVar));
        c.r(bm.M(8.0f));
        c.S.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        kdVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n6f.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(hd0 hd0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = hd0Var.i;
        if (hd0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        ed0 ed0Var = this.c;
        ed0Var.c = z;
        ed0Var.invalidate();
        this.y = hd0Var.f;
        jd0 jd0Var = this.E;
        if (jd0Var != null) {
            if (jd0Var.g) {
                jd0Var.g = false;
                jd0Var.b.n(jd0Var.a, jd0Var.e);
            }
            this.E = null;
        }
        jd0 jd0Var2 = hd0Var.j;
        if (jd0Var2 != null) {
            this.E = jd0Var2;
            ld0 ld0Var = new ld0(this, hd0Var, (byte) 0);
            if (!jd0Var2.g) {
                jd0Var2.g = true;
                jd0Var2.f = ld0Var;
                jd0Var2.b.a(jd0Var2.a, jd0Var2.e);
                jd0Var2.a();
            }
        }
        int i = znc.t0;
        gu5 gu5Var = hd0Var.c;
        String str = hd0Var.e;
        gu5 gu5Var2 = hd0Var.a;
        gu5 gu5Var3 = hd0Var.b;
        String str2 = hd0Var.d;
        BitmapDrawable bitmapDrawable = hd0Var.g;
        Object obj = hd0Var.h;
        mf0 mf0Var = ed0Var.a;
        mf0Var.getImageReceiver().d = i;
        mf0Var.getImageReceiver().W(gu5Var, str, gu5Var2, null, gu5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        mf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            nd0[] nd0VarArr = this.s;
            if (i2 < nd0VarArr.length) {
                nd0 nd0Var = nd0VarArr[i2];
                String M0 = wi6.M0(nd0Var.b, nd0Var.a);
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
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, nd0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new t(this, nd0Var, (byte) 23));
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
            timeInterpolator = a73.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final md0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                md0 md0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                        kd kdVar = md0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = t7f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        kdVar.setScaleX(f);
                        kdVar.setScaleY(f);
                        kdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        md0Var.c.setTranslationY(bm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-bm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        md0Var.w.setAlpha(floatValue2);
                        md0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final md0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                md0 md0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                        kd kdVar = md0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = t7f.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        kdVar.setScaleX(f);
                        kdVar.setScaleY(f);
                        kdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        md0Var.c.setTranslationY(bm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-bm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        md0Var.w.setAlpha(floatValue2);
                        md0Var.invalidate();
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
        ed0 ed0Var = this.c;
        boolean z = ed0Var.c;
        RadialProgress2 radialProgress2 = ed0Var.b;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == xw7.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.n(true, 1.0f);
                }
            } else if (i == xw7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        xw7.f(znc.t0).b(this, xw7.a2);
        xw7.f(znc.t0).b(this, xw7.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(znc.t0).n(this, xw7.a2);
        xw7.f(znc.t0).n(this, xw7.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            bm.g3(new vz(this, (byte) 8));
        }
        dm0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
