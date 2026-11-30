package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hi3 extends pk3 {
    public final ck3 c0;
    public final dk3 d0;

    public hi3(dk3 dk3Var, dk3 dk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ck3 ck3Var) {
        super(dk3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = dk3Var;
        this.c0 = ck3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new cs());
    }

    @Override
    public final void L() {
        int i;
        dk3 dk3Var = this.d0;
        hd hdVar = new hd(3, null, dk3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = dk3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = uv6.j(0, "step");
            Boolean bool = dk3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ii1 ii1Var = new ii1(j);
            ii1Var.v0 = new p(dk3Var, ii1Var, hdVar, (byte) 8);
            dk3Var.presentFragment(ii1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = dk3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{dk3Var.getUserConfig().e()} : new long[]{dk3Var.getUserConfig().e(), dk3Var.I});
            Boolean bool3 = dk3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            vd5 vd5Var = new vd5(bundle);
            vd5Var.Z = new zi3(dk3Var, hdVar);
            dk3Var.presentFragment(vd5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ce7.s1(i).G3(null, user, null, 0, null, false, false);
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
        int i2 = ck3.M;
        try {
            super.f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        dk3 dk3Var = this.d0;
        if (dk3Var.T0 == 15) {
            r7 r7Var = dk3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(xf3 xf3Var) {
        int i;
        if (xf3Var.getMessage() != null) {
            dk3 dk3Var = this.d0;
            i = ((e) dk3Var).currentAccount;
            TLRPC.TL_forumTopic f = dk3Var.getMessagesController().h4.f(-xf3Var.getDialogId(), y57.b2(i, xf3Var.getMessage().k, true, false));
            if (f != null) {
                if (dk3Var.n2) {
                    dk3Var.j3(xf3Var.getDialogId(), f.id, false, null);
                } else {
                    pp4.n(dk3Var, -xf3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(xf3 xf3Var) {
        ck3 ck3Var = this.c0;
        ck3Var.a.getClass();
        this.d0.C4(xf3Var, RecyclerView.S(xf3Var), 0.0f, ck3Var.d);
    }
}
