package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lib extends e11 implements a38 {
    public final long R1;
    public final vt0 S1;
    public final FrameLayout T1;
    public final hs4 U1;
    public Runnable V1;
    public final TLRPC.InputPeer W1;
    public final boolean X1;
    public wde Y1;
    public boolean Z1;

    public lib(Context context, krd krdVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, krdVar);
        TLRPC.InputPeer n1;
        boolean z;
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        if (j2 == 0) {
            n1 = null;
        } else {
            n1 = kq7.w1(this.a).n1(j2);
        }
        this.W1 = n1;
        sgb v = sgb.v(this.a, false);
        if (n1 != null && kq7.w1(v.a).r4.B0.f) {
            z = vk0.h().j();
        } else {
            z = true;
        }
        this.X1 = z;
        D();
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 15));
        this.m1.z1();
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        q0(ord.c5);
        this.R1 = j;
        vt0 vt0Var = new vt0(this.a, krdVar, context);
        TextView textView = (TextView) vt0Var.e;
        this.S1 = vt0Var;
        ((TextView) vt0Var.b).setText(qo6.G((int) Math.max(0L, j - sgb.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = qo6.N0(str3);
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
            String a0 = qo6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(an.X2(a0 == null ? qo6.N0(str2) : a0));
            textView.setMaxWidth(ns5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        pj6 pj6Var = new pj6(context, krdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.v6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        if (z) {
            pj6Var.setText(an.S2(qo6.M0(2131744420, null), -1, 0, new tcb(this, (byte) 9), null));
        } else {
            pj6Var.setText(an.X2(qo6.M0(2131744502, null)));
        }
        pj6Var.setGravity(17);
        pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()));
        frameLayout.addView(pj6Var, tzg.e(-2, -1, 17));
        qsd.h(ord.b5, krdVar, frameLayout);
        hs4 hs4Var = new hs4(getContext());
        this.U1 = hs4Var;
        this.b.addView(hs4Var, tzg.c(-1.0f, -1));
        wde wdeVar = this.Y1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        e38.f(this.a).n(this, e38.B3);
        e38.f(this.a).n(this, e38.E3);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new hz8(this, (byte) 28), this.K0);
        this.Y1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        vt0 vt0Var = this.S1;
        if (vt0Var == null) {
            return null;
        }
        return ((TextView) vt0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == e38.B3 || i == e38.E3) {
            wde wdeVar = this.Y1;
            if (wdeVar != null) {
                wdeVar.O(true);
            }
            long j = sgb.v(this.a, false).m().amount;
            long j2 = this.R1;
            ((TextView) this.S1.b).setText(qo6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            a11 a11Var = this.n1;
            if (a11Var != null) {
                a11Var.setTitle(F0());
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
        vt0 vt0Var = this.S1;
        if (vt0Var != null) {
            ((k25) vt0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        eu1 eu1Var;
        if (!this.X1) {
            sw2.v(null, 2131746962, new x51(j41.a(getContext()), this.K0), 2131624238, 36);
        } else if (sgb.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof rx1) {
                rx1 rx1Var = (rx1) R;
                if (rx1Var.g8() && (eu1Var = rx1Var.e0) != null) {
                    eu1Var.W();
                }
            }
            super.show();
            e38.f(this.a).b(this, e38.B3);
            e38.f(this.a).b(this, e38.E3);
        }
    }
}
