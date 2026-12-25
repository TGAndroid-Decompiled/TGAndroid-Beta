package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jo3 extends pq3 {
    public final dq3 f0;
    public final eq3 g0;

    public jo3(eq3 eq3Var, eq3 eq3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, dq3 dq3Var) {
        super(eq3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = eq3Var;
        this.f0 = dq3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new du());
    }

    @Override
    public final void L() {
        int i;
        eq3 eq3Var = this.g0;
        ef efVar = new ef(3, null, eq3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = eq3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i2 = hd9.i(0, "step");
            Boolean bool = eq3Var.K.has_username;
            if (bool != null) {
                i2.putBoolean("forcePublic", bool.booleanValue());
            }
            jl1 jl1Var = new jl1(i2);
            jl1Var.x0 = new o(eq3Var, jl1Var, efVar, (byte) 8);
            eq3Var.presentFragment(jl1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = eq3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{eq3Var.getUserConfig().e()} : new long[]{eq3Var.getUserConfig().e(), eq3Var.L});
            Boolean bool3 = eq3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            fp5 fp5Var = new fp5(bundle);
            fp5Var.a0 = new bp3(eq3Var, efVar);
            eq3Var.presentFragment(fp5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        cq7.w1(i).M3(null, user, null, 0, null, false, false);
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
        int i2 = dq3.P;
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        eq3 eq3Var = this.g0;
        if (eq3Var.W0 == 15) {
            t7 t7Var = eq3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(am3 am3Var) {
        int i;
        if (am3Var.getMessage() != null) {
            eq3 eq3Var = this.g0;
            i = ((e) eq3Var).currentAccount;
            TLRPC.TL_forumTopic g = eq3Var.getMessagesController().m4.g(-am3Var.getDialogId(), qh7.i2(i, am3Var.getMessage().k, true, false));
            if (g != null) {
                if (eq3Var.q2) {
                    eq3Var.r3(am3Var.getDialogId(), g.id, false, null);
                } else {
                    nx4.m(eq3Var, -am3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(am3 am3Var) {
        dq3 dq3Var = this.f0;
        dq3Var.a.getClass();
        this.g0.L4(am3Var, RecyclerView.U(am3Var), 0.0f, dq3Var.d);
    }
}
