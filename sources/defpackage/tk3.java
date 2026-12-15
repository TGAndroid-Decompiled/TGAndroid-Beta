package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tk3 extends ym3 {
    public final nm3 c0;
    public final om3 d0;

    public tk3(om3 om3Var, om3 om3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, nm3 nm3Var) {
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
            Bundle j = e37.j(0, "step");
            Boolean bool = om3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            sj1 sj1Var = new sj1(j);
            sj1Var.u0 = new p(om3Var, sj1Var, deVar, (byte) 8);
            om3Var.presentFragment(sj1Var);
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
            hj5 hj5Var = new hj5(bundle);
            hj5Var.X = new ll3(om3Var, deVar);
            om3Var.presentFragment(hj5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        mj7.s1(i).H3(null, user, null, 0, null, false, false);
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
            cg4.g(e, true);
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
    public final void o(ki3 ki3Var) {
        int i;
        if (ki3Var.getMessage() != null) {
            om3 om3Var = this.d0;
            i = ((e) om3Var).currentAccount;
            TLRPC.TL_forumTopic f = om3Var.getMessagesController().j4.f(-ki3Var.getDialogId(), bb7.c2(i, ki3Var.getMessage().k, true, false));
            if (f != null) {
                if (om3Var.n2) {
                    om3Var.k3(ki3Var.getDialogId(), f.id, false, null);
                } else {
                    ps4.m(om3Var, -ki3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(ki3 ki3Var) {
        nm3 nm3Var = this.c0;
        nm3Var.a.getClass();
        this.d0.E4(ki3Var, RecyclerView.T(ki3Var), 0.0f, nm3Var.d);
    }
}
