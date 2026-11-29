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
public final class jh2 extends nz0 {
    public static final int f2 = -2;
    public final TL_account.TL_connectedBot S1;
    public final TLRPC.User T1;
    public final u51 U1;
    public final LinearLayout V1;
    public final FrameLayout W1;
    public final c61 X1;
    public final c61 Y1;
    public ncc Z1;
    public boolean a2;
    public Boolean b2;
    public int c2;
    public int d2;
    public int e2;

    public jh2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, rg7 rg7Var, wqb wqbVar) {
        super(2, wqbVar, (Context) activity, false);
        this.S1 = tL_connectedBot;
        TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(tL_connectedBot.bot_id));
        this.T1 = Y1;
        this.E1 = hm.L(36.0f);
        this.u1 = 0.15f;
        u51 u51Var = new u51(activity, this.a, new rd2(this, (byte) 4), wqbVar);
        this.U1 = u51Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.a2 = tL_businessBotRecipients.exclude_selected;
        u51Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.V1 = linearLayout;
        linearLayout.setOrientation(1);
        rc0 rc0Var = new rc0((wqb) null);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(40.0f));
        rc0Var.q(Y1);
        df0Var.g(Y1, rc0Var);
        linearLayout.addView(df0Var, dve.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        asb.X(textView, brb.G6, wqbVar);
        textView.setGravity(17);
        textView.setTypeface(hm.o());
        textView.setText(nec.r(Y1));
        linearLayout.addView(textView, dve.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.o1.setTitle(nec.r(Y1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.y6, wqbVar);
        mk9.q(textView2, 17, null, 2131745256);
        linearLayout.addView(textView2, dve.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = nec.p(Y1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            asb.X(textView3, brb.Xc, wqbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, dve.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = brb.a7;
        t0(brb.v0(i, this.J0));
        L(i);
        this.c2 = this.H0;
        u99 u99Var = this.n1;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, hm.L(72.0f));
        this.n1.t1();
        this.n1.setOnItemClickListener(new u(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        frameLayout.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, brb.v0(i, this.J0)), brb.v0(i, this.J0), brb.v0(i, this.J0)}));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        this.X1 = c61Var;
        int v0 = brb.v0(brb.nk, this.J0);
        this.e2 = v0;
        c61Var.setColor(v0);
        c61Var.setText(nd6.M0(2131743826, null));
        c61Var.setOnClickListener(new c0(this, tL_connectedBot, rg7Var, (byte) 23));
        frameLayout.addView(c61Var, dve.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        c61 c61Var2 = new c61(wqbVar, activity, true);
        c61Var2.setRoundRadius(24);
        this.Y1 = c61Var2;
        c61Var2.setText(nd6.M0(2131752734, null));
        c61Var2.setOnClickListener(new tc1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(c61Var2, dve.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        Z0(false);
        FrameLayout.LayoutParams e = dve.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.u0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        ncc nccVar = this.Z1;
        if (nccVar != null) {
            nccVar.O(false);
        }
    }

    @Override
    public final boolean D() {
        u51 u51Var = this.U1;
        if (u51Var != null) {
            u51Var.g();
        }
        return false;
    }

    @Override
    public final boolean E() {
        u51 u51Var = this.U1;
        if (u51Var != null && u51Var.g()) {
            return false;
        }
        return this.d0;
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 4), this.J0);
        this.Z1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public final void M0(float f) {
        yoa titleTextView = this.o1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void Z0(boolean z) {
        final boolean z2;
        float f;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        float f9;
        int i2 = 0;
        u51 u51Var = this.U1;
        if (u51Var != null && u51Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.b2;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.b2 = Boolean.valueOf(z2);
        float f10 = 0.0f;
        c61 c61Var = this.Y1;
        c61 c61Var2 = this.X1;
        float f11 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            c61Var.setVisibility(i);
            c61Var.animate().cancel();
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            c61Var.setAlpha(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            c61Var.setScaleX(f7);
            if (z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            c61Var.setScaleY(f8);
            if (z2) {
                i2 = 8;
            }
            c61Var2.setVisibility(i2);
            c61Var2.animate().cancel();
            if (!z2) {
                f10 = 1.0f;
            }
            c61Var2.setAlpha(f10);
            if (!z2) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            c61Var2.setScaleX(f9);
            if (!z2) {
                f11 = 1.0f;
            }
            c61Var2.setScaleY(f11);
            return;
        }
        c61Var.setVisibility(0);
        ViewPropertyAnimator animate = c61Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f3);
        if (z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f4).setDuration(320L);
        r53 r53Var = r53.h;
        duration.setInterpolator(r53Var).withEndAction(new Runnable(this) {
            public final jh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                jh2 jh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            jh2Var.Y1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            jh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        c61Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = c61Var2.animate();
        if (!z2) {
            f10 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f10);
        if (!z2) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f5);
        if (!z2) {
            f11 = 1.0f;
        }
        scaleX2.scaleY(f11).setDuration(320L).setInterpolator(r53Var).withEndAction(new Runnable(this) {
            public final jh2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                jh2 jh2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            jh2Var.Y1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            jh2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void q0() {
        int i;
        try {
            super.q0();
            int i2 = brb.a7;
            int v0 = brb.v0(i2, this.J0);
            if (v0 != this.d2) {
                this.d2 = v0;
                t0(v0);
                FrameLayout frameLayout = this.W1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, v0), v0, v0}));
                }
            }
            int v02 = brb.v0(brb.nk, this.J0);
            c61 c61Var = this.X1;
            if (c61Var != null && v02 != this.e2) {
                this.e2 = v02;
                c61Var.setColor(v02);
            }
            int v03 = brb.v0(i2, this.J0);
            if (this.G0 < 0 && (i = this.H0) == this.c2 && v03 != i) {
                this.H0 = v03;
                this.c2 = v03;
                y0(v03);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
