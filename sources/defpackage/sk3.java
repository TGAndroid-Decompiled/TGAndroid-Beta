package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sk3 extends ym3 {
    public final nm3 c0;
    public final om3 d0;

    public sk3(om3 om3Var, om3 om3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, nm3 nm3Var) {
        super(om3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = om3Var;
        this.c0 = nm3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new bt());
    }

    @Override
    public final void L() {
        int i;
        om3 om3Var = this.d0;
        de deVar = new de(3, null, om3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = om3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = j47.j(0, "step");
            Boolean bool = om3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            pj1 pj1Var = new pj1(j);
            pj1Var.u0 = new p(om3Var, pj1Var, deVar, (byte) 8);
            om3Var.presentFragment(pj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = om3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{om3Var.getUserConfig().e()} : new long[]{om3Var.getUserConfig().e(), om3Var.I});
            Boolean bool3 = om3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            uj5 uj5Var = new uj5(bundle);
            uj5Var.X = new kl3(om3Var, deVar);
            om3Var.presentFragment(uj5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        pk7.u1(i).J3(null, user, null, 0, null, false, false);
    }

    @Override
    public final boolean O() {
        if (this.d0.T0 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        int i;
        b();
        int i2 = nm3.M;
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        om3 om3Var = this.d0;
        if (om3Var.T0 == 15) {
            t7 t7Var = om3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(ii3 ii3Var) {
        int i;
        if (ii3Var.getMessage() != null) {
            om3 om3Var = this.d0;
            i = ((e) om3Var).currentAccount;
            TLRPC.TL_forumTopic g = om3Var.getMessagesController().j4.g(-ii3Var.getDialogId(), fc7.f2(i, ii3Var.getMessage().k, true, false));
            if (g != null) {
                if (om3Var.n2) {
                    om3Var.k3(ii3Var.getDialogId(), g.id, false, null);
                } else {
                    ps4.m(om3Var, -ii3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(ii3 ii3Var) {
        nm3 nm3Var = this.c0;
        nm3Var.a.getClass();
        this.d0.E4(ii3Var, RecyclerView.U(ii3Var), 0.0f, nm3Var.d);
    }
}
