package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gl3 extends kn3 {
    public final ym3 f0;
    public final zm3 g0;

    public gl3(zm3 zm3Var, zm3 zm3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ym3 ym3Var) {
        super(zm3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = zm3Var;
        this.f0 = ym3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new nt());
    }

    @Override
    public final void L() {
        int i;
        zm3 zm3Var = this.g0;
        ze zeVar = new ze(3, null, zm3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = zm3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i2 = g59.i(0, "step");
            Boolean bool = zm3Var.K.has_username;
            if (bool != null) {
                i2.putBoolean("forcePublic", bool.booleanValue());
            }
            uj1 uj1Var = new uj1(i2);
            uj1Var.x0 = new p(zm3Var, uj1Var, zeVar, (byte) 8);
            zm3Var.presentFragment(uj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = zm3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{zm3Var.getUserConfig().e()} : new long[]{zm3Var.getUserConfig().e(), zm3Var.L});
            Boolean bool3 = zm3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            nj5 nj5Var = new nj5(bundle);
            nj5Var.a0 = new yl3(zm3Var, zeVar);
            zm3Var.presentFragment(nj5Var);
        }
    }

    @Override
    public final void M(qzc qzcVar) {
        gj7.w1(zm3.m2(this.g0)).N3(null, qzcVar, null, 0, null, false, false);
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
        int i2 = ym3.P;
        try {
            super.f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        zm3 zm3Var = this.g0;
        if (zm3Var.W0 == 15) {
            r7 r7Var = zm3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(xi3 xi3Var) {
        if (xi3Var.getMessage() != null) {
            zm3 zm3Var = this.g0;
            TLRPC.TL_forumTopic g = zm3Var.getMessagesController().m4.g(-xi3Var.getDialogId(), xa7.j2(zm3.l2(zm3Var), xi3Var.getMessage().k, true, false));
            if (g != null) {
                if (zm3Var.q2) {
                    zm3Var.r3(xi3Var.getDialogId(), g.id, false, null);
                } else {
                    kt4.m(zm3Var, -xi3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(xi3 xi3Var) {
        ym3 ym3Var = this.f0;
        ym3Var.a.getClass();
        this.g0.L4(xi3Var, RecyclerView.U(xi3Var), 0.0f, ym3Var.d);
    }
}
