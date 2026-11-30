package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r1b extends oy0 implements ap7 {
    public final long S1;
    public final dr0 T1;
    public final FrameLayout U1;
    public final pk4 V1;
    public Runnable W1;
    public final TLRPC.InputPeer X1;
    public final boolean Y1;
    public ccc Z1;
    public boolean a2;

    public r1b(Context context, kqb kqbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, kqbVar);
        TLRPC.InputPeer j1;
        boolean z;
        String str2;
        String str3;
        this.u1 = 0.2f;
        this.W1 = runnable;
        if (j2 == 0) {
            j1 = null;
        } else {
            j1 = ce7.s1(this.a).j1(j2);
        }
        this.X1 = j1;
        wza v = wza.v(this.a, false);
        if (j1 != null && ce7.s1(v.a).l4.t0.f) {
            z = di0.h().j();
        } else {
            z = true;
        }
        this.Y1 = z;
        J();
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new b69(this, (byte) 13));
        this.n1.u1();
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        t0(pqb.i5);
        this.S1 = j;
        dr0 dr0Var = new dr0(this.a, kqbVar, context);
        TextView textView = (TextView) dr0Var.e;
        this.T1 = dr0Var;
        ((TextView) dr0Var.b).setText(sc6.G((int) Math.max(0L, j - wza.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = sc6.N0(str3);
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
            String a0 = sc6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(gl.T2(a0 == null ? sc6.N0(str2) : a0));
            textView.setMaxWidth(jh5.a(textView.getText(), textView.getPaint()));
        }
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        s76 s76Var = new s76(context, kqbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.B6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        if (z) {
            s76Var.setText(gl.O2(sc6.M0(2131744616, null), -1, 0, new epa(this, (byte) 14), null));
        } else {
            s76Var.setText(gl.T2(sc6.M0(2131744698, null)));
        }
        s76Var.setGravity(17);
        s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()));
        frameLayout.addView(s76Var, que.e(-2, -1, 17));
        nrb.h(pqb.h5, kqbVar, frameLayout);
        pk4 pk4Var = new pk4(getContext());
        this.V1 = pk4Var;
        this.b.addView(pk4Var, que.c(-1.0f, -1));
        ccc cccVar = this.Z1;
        if (cccVar != null) {
            cccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        ep7.f(this.a).n(this, ep7.x3);
        ep7.f(this.a).n(this, ep7.A3);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new jl8(this, (byte) 26), this.J0);
        this.Z1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        dr0 dr0Var = this.T1;
        if (dr0Var == null) {
            return null;
        }
        return ((TextView) dr0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ep7.x3 || i == ep7.A3) {
            ccc cccVar = this.Z1;
            if (cccVar != null) {
                cccVar.O(true);
            }
            long j = wza.v(this.a, false).m().amount;
            long j2 = this.S1;
            ((TextView) this.T1.b).setText(sc6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            ky0 ky0Var = this.o1;
            if (ky0Var != null) {
                ky0Var.setTitle(K0());
            }
            if (j >= j2 && (runnable = this.W1) != null) {
                runnable.run();
                this.W1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dr0 dr0Var = this.T1;
        if (dr0Var != null) {
            ((fu4) dr0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        if (!this.Y1) {
            ks2.v(null, 2131747116, new e31(p11.a(getContext()), this.J0), 2131624223, 36);
        } else if (wza.v(this.a, false).m().amount >= this.S1) {
            Runnable runnable = this.W1;
            if (runnable != null) {
                runnable.run();
                this.W1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof cv1) {
                cv1 cv1Var = (cv1) Q;
                if (cv1Var.X7() && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.U();
                }
            }
            super.show();
            ep7.f(this.a).b(this, ep7.x3);
            ep7.f(this.a).b(this, ep7.A3);
        }
    }
}
