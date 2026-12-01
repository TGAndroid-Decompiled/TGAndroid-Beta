package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dj3 extends jl3 {
    public final xk3 c0;
    public final yk3 d0;

    public dj3(yk3 yk3Var, yk3 yk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, xk3 xk3Var) {
        super(yk3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = yk3Var;
        this.c0 = xk3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new bs());
    }

    @Override
    public final void L() {
        int i;
        yk3 yk3Var = this.d0;
        hd hdVar = new hd(3, null, yk3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = yk3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = sw6.j(0, "step");
            Boolean bool = yk3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ui1 ui1Var = new ui1(j);
            ui1Var.v0 = new p(yk3Var, ui1Var, hdVar, (byte) 8);
            yk3Var.presentFragment(ui1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = yk3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{yk3Var.getUserConfig().e()} : new long[]{yk3Var.getUserConfig().e(), yk3Var.I});
            Boolean bool3 = yk3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            yf5 yf5Var = new yf5(bundle);
            yf5Var.Z = new vj3(yk3Var, hdVar);
            yk3Var.presentFragment(yf5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        fg7.s1(yk3.g2(this.d0)).G3(null, user, null, 0, null, false, false);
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
        int i2 = xk3.M;
        try {
            super.f();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        yk3 yk3Var = this.d0;
        if (yk3Var.T0 == 15) {
            r7 r7Var = yk3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(tg3 tg3Var) {
        if (tg3Var.getMessage() != null) {
            yk3 yk3Var = this.d0;
            TLRPC.TL_forumTopic f = yk3Var.getMessagesController().h4.f(-tg3Var.getDialogId(), a87.b2(yk3.e2(yk3Var), tg3Var.getMessage().k, true, false));
            if (f != null) {
                if (yk3Var.n2) {
                    yk3Var.j3(tg3Var.getDialogId(), f.id, false, null);
                } else {
                    rq4.n(yk3Var, -tg3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(tg3 tg3Var) {
        xk3 xk3Var = this.c0;
        xk3Var.a.getClass();
        this.d0.C4(tg3Var, RecyclerView.S(tg3Var), 0.0f, xk3Var.d);
    }
}
