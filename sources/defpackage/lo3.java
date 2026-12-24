package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lo3 extends rq3 {
    public final fq3 f0;
    public final gq3 g0;

    public lo3(gq3 gq3Var, gq3 gq3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, fq3 fq3Var) {
        super(gq3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = gq3Var;
        this.f0 = fq3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new du());
    }

    @Override
    public final void L() {
        int i;
        gq3 gq3Var = this.g0;
        ef efVar = new ef(3, null, gq3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = gq3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i2 = dg9.i(0, "step");
            Boolean bool = gq3Var.K.has_username;
            if (bool != null) {
                i2.putBoolean("forcePublic", bool.booleanValue());
            }
            ll1 ll1Var = new ll1(i2);
            ll1Var.x0 = new o(gq3Var, ll1Var, efVar, (byte) 8);
            gq3Var.presentFragment(ll1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = gq3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{gq3Var.getUserConfig().e()} : new long[]{gq3Var.getUserConfig().e(), gq3Var.L});
            Boolean bool3 = gq3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            jp5 jp5Var = new jp5(bundle);
            jp5Var.a0 = new dp3(gq3Var, efVar);
            gq3Var.presentFragment(jp5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        pq7.v1(i).L3(null, user, null, 0, null, false, false);
    }

    @Override
    public final boolean O() {
        if (this.g0.W0 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        int i;
        b();
        int i2 = fq3.P;
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        gq3 gq3Var = this.g0;
        if (gq3Var.W0 == 15) {
            t7 t7Var = gq3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(cm3 cm3Var) {
        int i;
        if (cm3Var.getMessage() != null) {
            gq3 gq3Var = this.g0;
            i = ((e) gq3Var).currentAccount;
            TLRPC.TL_forumTopic g = gq3Var.getMessagesController().m4.g(-cm3Var.getDialogId(), fi7.i2(i, cm3Var.getMessage().k, true, false));
            if (g != null) {
                if (gq3Var.q2) {
                    gq3Var.r3(cm3Var.getDialogId(), g.id, false, null);
                } else {
                    px4.m(gq3Var, -cm3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(cm3 cm3Var) {
        fq3 fq3Var = this.f0;
        fq3Var.a.getClass();
        this.g0.L4(cm3Var, RecyclerView.U(cm3Var), 0.0f, fq3Var.d);
    }
}
