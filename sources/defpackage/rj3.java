package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rj3 extends ul3 {
    public final il3 f0;
    public final jl3 g0;

    public rj3(jl3 jl3Var, jl3 jl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, il3 il3Var) {
        super(jl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = jl3Var;
        this.f0 = il3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new pt());
    }

    @Override
    public final void L() {
        int i;
        jl3 jl3Var = this.g0;
        bf bfVar = new bf(3, null, jl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = jl3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle h = dd8.h(0, "step");
            Boolean bool = jl3Var.K.has_username;
            if (bool != null) {
                h.putBoolean("forcePublic", bool.booleanValue());
            }
            ej1 ej1Var = new ej1(h);
            ej1Var.x0 = new p(jl3Var, ej1Var, bfVar, (byte) 8);
            jl3Var.presentFragment(ej1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = jl3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{jl3Var.getUserConfig().e()} : new long[]{jl3Var.getUserConfig().e(), jl3Var.L});
            Boolean bool3 = jl3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            qg5 qg5Var = new qg5(bundle);
            qg5Var.a0 = new jk3(jl3Var, bfVar);
            jl3Var.presentFragment(qg5Var);
        }
    }

    @Override
    public final void M(s8d s8dVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        gg7.w1(i).L3(null, s8dVar, null, 0, null, false, false);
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
        int i2 = il3.P;
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        jl3 jl3Var = this.g0;
        if (jl3Var.W0 == 15) {
            t7 t7Var = jl3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(hh3 hh3Var) {
        int i;
        if (hh3Var.getMessage() != null) {
            jl3 jl3Var = this.g0;
            i = ((e) jl3Var).currentAccount;
            fyb g = jl3Var.getMessagesController().m4.g(-hh3Var.getDialogId(), z77.j2(i, hh3Var.getMessage().k, true, false));
            if (g != null) {
                if (jl3Var.q2) {
                    jl3Var.r3(hh3Var.getDialogId(), g.id, false, null);
                } else {
                    xq4.m(jl3Var, -hh3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(hh3 hh3Var) {
        il3 il3Var = this.f0;
        il3Var.a.getClass();
        this.g0.L4(hh3Var, RecyclerView.U(hh3Var), 0.0f, il3Var.d);
    }
}
