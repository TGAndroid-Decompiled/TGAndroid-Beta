package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fj3 extends ml3 {
    public final al3 c0;
    public final bl3 d0;

    public fj3(bl3 bl3Var, bl3 bl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, al3 al3Var) {
        super(bl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = bl3Var;
        this.c0 = al3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new ct());
    }

    @Override
    public final void L() {
        int i;
        bl3 bl3Var = this.d0;
        ie ieVar = new ie(3, null, bl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = ow6.j(0, "step");
            Boolean bool = bl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            gj1 gj1Var = new gj1(j);
            gj1Var.v0 = new p(bl3Var, gj1Var, ieVar, (byte) 8);
            bl3Var.presentFragment(gj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bl3Var.getUserConfig().e()} : new long[]{bl3Var.getUserConfig().e(), bl3Var.I});
            Boolean bool3 = bl3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            re5 re5Var = new re5(bundle);
            re5Var.Z = new xj3(bl3Var, ieVar);
            bl3Var.presentFragment(re5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ye7.t1(i).H3(null, user, null, 0, null, false, false);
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
        int i2 = al3.M;
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        bl3 bl3Var = this.d0;
        if (bl3Var.T0 == 15) {
            r7 r7Var = bl3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(xg3 xg3Var) {
        int i;
        if (xg3Var.getMessage() != null) {
            bl3 bl3Var = this.d0;
            i = ((e) bl3Var).currentAccount;
            TLRPC.TL_forumTopic f = bl3Var.getMessagesController().h4.f(-xg3Var.getDialogId(), s67.b2(i, xg3Var.getMessage().k, true, false));
            if (f != null) {
                if (bl3Var.n2) {
                    bl3Var.k3(xg3Var.getDialogId(), f.id, false, null);
                } else {
                    up4.n(bl3Var, -xg3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void v(xg3 xg3Var) {
        al3 al3Var = this.c0;
        al3Var.a.getClass();
        this.d0.D4(xg3Var, RecyclerView.S(xg3Var), 0.0f, al3Var.d);
    }
}
