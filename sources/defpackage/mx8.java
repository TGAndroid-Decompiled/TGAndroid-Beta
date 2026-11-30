package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class mx8 extends FrameLayout implements ap7 {
    public final uq0 a;
    public final llc b;
    public final h8b c;
    public final lx8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final om8 w;

    public mx8(Context context, h8b h8bVar, final sia siaVar) {
        super(context);
        this.s = new Rect();
        this.c = h8bVar;
        Objects.requireNonNull(h8bVar);
        this.w = new om8(h8bVar, (byte) 17);
        final tia tiaVar = (tia) this;
        uq0 uq0Var = new uq0(tiaVar, context, siaVar, (byte) 2);
        this.a = uq0Var;
        uq0Var.setAllowDisallowInterceptTouch(true);
        lx8 lx8Var = new lx8(tiaVar);
        this.d = lx8Var;
        lx8Var.a = h8bVar.a();
        uq0Var.setAdapter(lx8Var);
        uq0Var.setTranslationY(gl.M(42.0f));
        llc l = uq0Var.l(10, true);
        this.b = l;
        l.h(pqb.xi, pqb.G6, pqb.vi, pqb.yi, pqb.s8);
        l.r = 12;
        l.setPreTabClick(new afc() {
            @Override
            public final Object h(Integer num, Object obj) {
                s8b storiesController;
                byte b = r3;
                final sia siaVar2 = siaVar;
                tia tiaVar2 = tiaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (tiaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(siaVar2.a, siaVar2.b, siaVar2.c, new qia(siaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tiaVar2.f) {
                            final int intValue = num.intValue();
                            sla slaVar = siaVar2.d;
                            e eVar = slaVar.y1;
                            storiesController = slaVar.getStoriesController();
                            if (storiesController.h(slaVar.m1)) {
                                gv5 K = gv5.K(eVar, view);
                                K.Z(new tv8(siaVar2));
                                K.b(2131231770, sc6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                slaVar.g(new gh9(K, (byte) 9), eVar, slaVar.m1, intValue);
                                K.b(2131232124, sc6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, sc6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, sc6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        l.setOnTabLongClick(new afc() {
            @Override
            public final Object h(Integer num, Object obj) {
                s8b storiesController;
                byte b = r3;
                final sia siaVar2 = siaVar;
                tia tiaVar2 = tiaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (tiaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ij.P(siaVar2.a, siaVar2.b, siaVar2.c, new qia(siaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !tiaVar2.f) {
                            final int intValue = num.intValue();
                            sla slaVar = siaVar2.d;
                            e eVar = slaVar.y1;
                            storiesController = slaVar.getStoriesController();
                            if (storiesController.h(slaVar.m1)) {
                                gv5 K = gv5.K(eVar, view);
                                K.Z(new tv8(siaVar2));
                                K.b(2131231770, sc6.M0(2131744447, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                slaVar.g(new gh9(K, (byte) 9), eVar, slaVar.m1, intValue);
                                K.b(2131232124, sc6.M0(2131744442, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232800, sc6.M0(2131744439, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, sc6.M0(2131744445, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sia siaVar3 = siaVar2;
                                        switch (b2) {
                                            case 0:
                                                sla slaVar2 = siaVar3.d;
                                                slaVar2.U0(i, slaVar2.m1, slaVar2.y1);
                                                return;
                                            case 1:
                                                sla slaVar3 = siaVar3.d;
                                                slaVar3.W0(i, slaVar3.m1, slaVar3.y1);
                                                return;
                                            case 2:
                                                siaVar3.d.o1(i);
                                                return;
                                            default:
                                                sla slaVar4 = siaVar3.d;
                                                slaVar4.V0(i, slaVar4.m1, slaVar4.y1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(l, que.e(-1, 42, 48));
        c(!h8bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        int i;
        llc llcVar = this.b;
        if (llcVar != null) {
            i = llcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        h8b h8bVar = this.c;
        boolean a = h8bVar.a();
        lx8 lx8Var = this.d;
        lx8Var.a = a;
        this.a.m(true);
        c(!h8bVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (lx8Var.i(i2) != -1) {
                gl.e3(new jx8(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (llcVar != null && i > 0 && h8bVar.b(i) == null) {
            llcVar.e(0, 0);
        }
    }

    public abstract void b();

    public final void c(boolean z, boolean z2, boolean z3) {
        if (this.r == z && !z3) {
            return;
        }
        this.r = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.n = f;
            b();
            return;
        }
        float f2 = this.n;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.h = ofFloat;
        ofFloat.setDuration(480L);
        this.h.setInterpolator(t43.h);
        this.h.addUpdateListener(new i08(this, (byte) 20));
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l3 && ((Long) objArr[0]).longValue() == this.c.b) {
            a();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.r && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.n;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h8b h8bVar = this.c;
        ep7.f(h8bVar.a).b(this, ep7.l3);
        if (this.r != h8bVar.h.isEmpty() && this.d.a == h8bVar.a()) {
            return;
        }
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.c.a).n(this, ep7.l3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            gl.e3(new jx8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        float f;
        float f2;
        if (this.f != z) {
            this.f = z;
            llc llcVar = this.b;
            llcVar.setReordering(z);
            boolean z2 = this.f;
            tia tiaVar = (tia) this;
            sla slaVar = tiaVar.x;
            TextView textView = slaVar.t0;
            textView.setVisibility(0);
            ViewPropertyAnimator animate = textView.animate();
            float f3 = 1.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z2) {
                f3 = 0.4f;
            }
            scaleX.scaleY(f3).withEndAction(new q58((byte) 14, tiaVar, z2)).start();
            slaVar.G1(true);
            slaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new kx8(profileActivity, (byte) 0));
                }
            }
            if (!z) {
                gl.r(this.w);
                h8b h8bVar = this.c;
                h8bVar.e();
                h8bVar.f(false);
                int currentPosition = llcVar.getCurrentPosition();
                lx8 lx8Var = this.d;
                int f4 = lx8Var.f(currentPosition);
                this.a.m(true);
                int i = lx8Var.i(f4);
                llcVar.f(0.0f, i, i);
            }
        }
    }
}
