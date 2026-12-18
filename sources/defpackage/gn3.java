package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gn3 extends mp3 {
    public final ap3 f0;
    public final bp3 g0;

    public gn3(bp3 bp3Var, bp3 bp3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ap3 ap3Var) {
        super(bp3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = bp3Var;
        this.f0 = ap3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new ct());
    }

    @Override
    public final void L() {
        int i;
        bp3 bp3Var = this.g0;
        ee eeVar = new ee(3, null, bp3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bp3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = le9.j(0, "step");
            Boolean bool = bp3Var.K.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            mk1 mk1Var = new mk1(j);
            mk1Var.x0 = new o(bp3Var, mk1Var, eeVar, (byte) 8);
            bp3Var.presentFragment(mk1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bp3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bp3Var.getUserConfig().e()} : new long[]{bp3Var.getUserConfig().e(), bp3Var.L});
            Boolean bool3 = bp3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            co5 co5Var = new co5(bundle);
            co5Var.a0 = new yn3(bp3Var, eeVar);
            bp3Var.presentFragment(co5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        ep7.s1(i).H3(null, user, null, 0, null, false, false);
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
        int i2 = ap3.P;
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        bp3 bp3Var = this.g0;
        if (bp3Var.W0 == 15) {
            t7 t7Var = bp3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(yk3 yk3Var) {
        int i;
        if (yk3Var.getMessage() != null) {
            bp3 bp3Var = this.g0;
            i = ((e) bp3Var).currentAccount;
            TLRPC.TL_forumTopic f = bp3Var.getMessagesController().m4.f(-yk3Var.getDialogId(), ug7.e2(i, yk3Var.getMessage().k, true, false));
            if (f != null) {
                if (bp3Var.q2) {
                    bp3Var.r3(yk3Var.getDialogId(), f.id, false, null);
                } else {
                    lw4.m(bp3Var, -yk3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void v(yk3 yk3Var) {
        ap3 ap3Var = this.f0;
        ap3Var.a.getClass();
        this.g0.L4(yk3Var, RecyclerView.U(yk3Var), 0.0f, ap3Var.d);
    }
}
