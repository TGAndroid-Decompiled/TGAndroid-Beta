package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a9b extends d01 implements ax7 {
    public final long R1;
    public final ys0 S1;
    public final FrameLayout T1;
    public final mo4 U1;
    public Runnable V1;
    public final g8c W1;
    public final boolean X1;
    public f8f Y1;
    public boolean Z1;

    public a9b(Context context, ule uleVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, uleVar);
        g8c n1;
        boolean z;
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        if (j2 == 0) {
            n1 = null;
        } else {
            n1 = mk7.w1(this.a).n1(j2);
        }
        this.W1 = n1;
        h7b v = h7b.v(this.a, false);
        if (n1 != null && mk7.w1(v.a).r4.B0.f) {
            z = ck0.h().j();
        } else {
            z = true;
        }
        this.X1 = z;
        D();
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new c99(this, (byte) 15));
        this.m1.z1();
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        q0(yle.c5);
        this.R1 = j;
        ys0 ys0Var = new ys0(this.a, uleVar, context);
        TextView textView = (TextView) ys0Var.e;
        this.S1 = ys0Var;
        ((TextView) ys0Var.b).setText(fj6.G((int) Math.max(0L, j - h7b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            if (i != 2) {
                if (i == 7) {
                    str2 = "StarsNeededTextKeepBotSubscription";
                } else if (i == 8) {
                    str2 = "StarsNeededTextKeepBizSubscription";
                } else if (i != 3) {
                    if (i == 4) {
                        str2 = "StarsNeededTextLink";
                        if (str == null) {
                            str3 = "StarsNeededTextLink";
                        } else {
                            str3 = "StarsNeededTextLink_" + str.toLowerCase();
                        }
                        String N0 = fj6.N0(str3);
                        if ((N0.startsWith("LOC_ERR") ? null : N0) != null) {
                            str2 = str3;
                        }
                    } else if (i == 5) {
                        str2 = "StarsNeededTextReactions";
                    } else if (i == 6) {
                        str2 = "StarsNeededTextGift";
                    } else if (i == 12) {
                        str2 = "StarsNeededTextGiftChannel";
                    } else if (i == 13) {
                        str2 = "StarsNeededTextPrivateMessage";
                    } else if (i == 10) {
                        str2 = "StarsNeededTextGiftUpgrade";
                    } else if (i == 11) {
                        str2 = "StarsNeededTextGiftTransfer";
                    } else if (i == 9) {
                        str2 = "StarsNeededBizText";
                    } else if (i == 14) {
                        str2 = "StarsNeededTextGiftBuyResale";
                    } else if (i == 15) {
                        str2 = "StarsNeededTextSearch";
                    } else if (i == 16) {
                        str2 = "StarsNeededRemoveGiftDescription";
                    } else if (i == 17) {
                        str2 = "StarsNeededLiveComments";
                    } else {
                        str2 = "StarsNeededText";
                    }
                }
            }
            str2 = "StarsNeededTextKeepSubscription";
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = fj6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(nm.X2(a0 == null ? fj6.N0(str2) : a0));
            textView.setMaxWidth(an5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        od6 od6Var = new od6(context, uleVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.v6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        if (z) {
            od6Var.setText(nm.S2(fj6.M0(2131744387, null), -1, 0, new qwa(this, (byte) 14), null));
        } else {
            od6Var.setText(nm.X2(fj6.M0(2131744469, null)));
        }
        od6Var.setGravity(17);
        od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()));
        frameLayout.addView(od6Var, euh.e(-2, -1, 17));
        ane.h(yle.b5, uleVar, frameLayout);
        mo4 mo4Var = new mo4(getContext());
        this.U1 = mo4Var;
        this.b.addView(mo4Var, euh.c(-1.0f, -1));
        f8f f8fVar = this.Y1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        ex7.f(this.a).n(this, ex7.B3);
        ex7.f(this.a).n(this, ex7.E3);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new ps8(this, (byte) 28), this.K0);
        this.Y1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        ys0 ys0Var = this.S1;
        if (ys0Var == null) {
            return null;
        }
        return ((TextView) ys0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ex7.B3 || i == ex7.E3) {
            f8f f8fVar = this.Y1;
            if (f8fVar != null) {
                f8fVar.O(true);
            }
            long j = h7b.v(this.a, false).m().amount;
            long j2 = this.R1;
            ((TextView) this.S1.b).setText(fj6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            a01 a01Var = this.n1;
            if (a01Var != null) {
                a01Var.setTitle(F0());
            }
            if (j >= j2 && (runnable = this.V1) != null) {
                runnable.run();
                this.V1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ys0 ys0Var = this.S1;
        if (ys0Var != null) {
            ((ly4) ys0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        if (!this.X1) {
            eu2.v(null, 2131746929, new v41(i31.a(getContext()), this.K0), 2131624238, 36);
        } else if (h7b.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof yv1) {
                yv1 yv1Var = (yv1) R;
                if (yv1Var.g8() && (ts1Var = yv1Var.e0) != null) {
                    ts1Var.X();
                }
            }
            super.show();
            ex7.f(this.a).b(this, ex7.B3);
            ex7.f(this.a).b(this, ex7.E3);
        }
    }
}
