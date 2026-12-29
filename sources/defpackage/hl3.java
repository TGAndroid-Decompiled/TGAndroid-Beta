package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hl3 extends ln3 {
    public final zm3 f0;
    public final an3 g0;

    public hl3(an3 an3Var, an3 an3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, zm3 zm3Var) {
        super(an3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = an3Var;
        this.f0 = zm3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new nt());
    }

    @Override
    public final void L() {
        int i;
        an3 an3Var = this.g0;
        ze zeVar = new ze(3, null, an3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = an3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i2 = y69.i(0, "step");
            Boolean bool = an3Var.K.has_username;
            if (bool != null) {
                i2.putBoolean("forcePublic", bool.booleanValue());
            }
            vj1 vj1Var = new vj1(i2);
            vj1Var.x0 = new p(an3Var, vj1Var, zeVar, (byte) 8);
            an3Var.presentFragment(vj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = an3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{an3Var.getUserConfig().e()} : new long[]{an3Var.getUserConfig().e(), an3Var.L});
            Boolean bool3 = an3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            pj5 pj5Var = new pj5(bundle);
            pj5Var.a0 = new zl3(an3Var, zeVar);
            an3Var.presentFragment(pj5Var);
        }
    }

    @Override
    public final void M(k2d k2dVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        mk7.w1(i).L3(null, k2dVar, null, 0, null, false, false);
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
        int i2 = zm3.P;
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        an3 an3Var = this.g0;
        if (an3Var.W0 == 15) {
            r7 r7Var = an3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(yi3 yi3Var) {
        int i;
        if (yi3Var.getMessage() != null) {
            an3 an3Var = this.g0;
            i = ((e) an3Var).currentAccount;
            TLRPC.TL_forumTopic g = an3Var.getMessagesController().m4.g(-yi3Var.getDialogId(), dc7.j2(i, yi3Var.getMessage().k, true, false));
            if (g != null) {
                if (an3Var.q2) {
                    an3Var.r3(yi3Var.getDialogId(), g.id, false, null);
                } else {
                    lt4.m(an3Var, -yi3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(yi3 yi3Var) {
        zm3 zm3Var = this.f0;
        zm3Var.a.getClass();
        this.g0.L4(yi3Var, RecyclerView.U(yi3Var), 0.0f, zm3Var.d);
    }
}
