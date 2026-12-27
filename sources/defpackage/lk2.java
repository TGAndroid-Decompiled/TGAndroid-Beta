package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class lk2 extends e11 {
    public static final int e2 = -2;
    public final TL_account.TL_connectedBot R1;
    public final TLRPC.User S1;
    public final o71 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final z71 W1;
    public final z71 X1;
    public wde Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public lk2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, xr7 xr7Var, krd krdVar) {
        super(2, krdVar, (Context) activity, false);
        this.R1 = tL_connectedBot;
        TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(tL_connectedBot.bot_id));
        this.S1 = b2;
        this.D1 = an.M(36.0f);
        this.t1 = 0.15f;
        o71 o71Var = new o71(activity, this.a, new xc2(this, (byte) 6), krdVar);
        this.T1 = o71Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.Z1 = tL_businessBotRecipients.exclude_selected;
        o71Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        je0 je0Var = new je0((krd) null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(40.0f));
        je0Var.q(b2);
        vg0Var.g(b2, je0Var);
        linearLayout.addView(vg0Var, tzg.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        qsd.X(textView, ord.A6, krdVar);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setText(zfe.r(b2));
        linearLayout.addView(textView, tzg.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(zfe.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.s6, krdVar);
        de9.p(textView2, 17, null, 2131745116);
        linearLayout.addView(textView2, tzg.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = zfe.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            qsd.X(textView3, ord.Rc, krdVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, tzg.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = ord.U6;
        p0(ord.u0(i, this.K0));
        G(i);
        this.b2 = this.I0;
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, an.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, ord.u0(i, this.K0)), ord.u0(i, this.K0), ord.u0(i, this.K0)}));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        this.W1 = z71Var;
        int u0 = ord.u0(ord.fk, this.K0);
        this.d2 = u0;
        z71Var.setColor(u0);
        z71Var.setText(qo6.M0(2131743654, null));
        z71Var.setOnClickListener(new b0(this, tL_connectedBot, xr7Var, (byte) 23));
        frameLayout.addView(z71Var, tzg.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        z71 z71Var2 = new z71(krdVar, activity, true);
        z71Var2.setRoundRadius(24);
        this.X1 = z71Var2;
        z71Var2.setText(qo6.M0(2131752728, null));
        z71Var2.setOnClickListener(new pe1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(z71Var2, tzg.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = tzg.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        wde wdeVar = this.Y1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        o71 o71Var = this.T1;
        if (o71Var != null && o71Var.g()) {
            return false;
        }
        return this.f0;
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new hc2(this, (byte) 4), this.K0);
        this.Y1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void H0(float f) {
        i5b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        o71 o71Var = this.T1;
        if (o71Var != null && o71Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.a2;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.a2 = Boolean.valueOf(z2);
        float f9 = 0.0f;
        z71 z71Var = this.X1;
        z71 z71Var2 = this.W1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            z71Var.setVisibility(i);
            z71Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            z71Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            z71Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            z71Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            z71Var2.setVisibility(i2);
            z71Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            z71Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            z71Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            z71Var2.setScaleY(f10);
            return;
        }
        z71Var.setVisibility(0);
        ViewPropertyAnimator animate = z71Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(320L);
        d93 d93Var = d93.h;
        duration.setInterpolator(d93Var).withEndAction(new Runnable(this) {
            public final lk2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                lk2 lk2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            lk2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            lk2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        z71Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = z71Var2.animate();
        if (!z2) {
            f9 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f9);
        if (!z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
        if (!z2) {
            f10 = 1.0f;
        }
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(d93Var).withEndAction(new Runnable(this) {
            public final lk2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                lk2 lk2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            lk2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            lk2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void m0() {
        int i;
        try {
            super.m0();
            int i2 = ord.U6;
            int u0 = ord.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = ord.u0(ord.fk, this.K0);
            z71 z71Var = this.W1;
            if (z71Var != null && u02 != this.d2) {
                this.d2 = u02;
                z71Var.setColor(u02);
            }
            int u03 = ord.u0(i2, this.K0);
            if (this.H0 < 0 && (i = this.I0) == this.b2 && u03 != i) {
                this.I0 = u03;
                this.b2 = u03;
                u0(u03);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        o71 o71Var = this.T1;
        if (o71Var != null) {
            o71Var.g();
        }
        return false;
    }
}
