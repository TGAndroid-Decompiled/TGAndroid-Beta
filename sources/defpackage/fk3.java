package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fk3 extends lm3 {
    public final zl3 c0;
    public final am3 d0;

    public fk3(am3 am3Var, am3 am3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, zl3 zl3Var) {
        super(am3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = am3Var;
        this.c0 = zl3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new at());
    }

    @Override
    public final void L() {
        int i;
        am3 am3Var = this.d0;
        ce ceVar = new ce(3, null, am3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = am3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = xz6.j(0, "step");
            Boolean bool = am3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            pj1 pj1Var = new pj1(j);
            pj1Var.u0 = new p(am3Var, pj1Var, ceVar, (byte) 8);
            am3Var.presentFragment(pj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = am3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{am3Var.getUserConfig().e()} : new long[]{am3Var.getUserConfig().e(), am3Var.I});
            Boolean bool3 = am3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            ji5 ji5Var = new ji5(bundle);
            ji5Var.X = new xk3(am3Var, ceVar);
            am3Var.presentFragment(ji5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        li7.s1(i).H3(null, user, null, 0, null, false, false);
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
        int i2 = zl3.M;
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        am3 am3Var = this.d0;
        if (am3Var.T0 == 15) {
            t7 t7Var = am3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(xh3 xh3Var) {
        int i;
        if (xh3Var.getMessage() != null) {
            am3 am3Var = this.d0;
            i = ((e) am3Var).currentAccount;
            TLRPC.TL_forumTopic f = am3Var.getMessagesController().j4.f(-xh3Var.getDialogId(), ca7.c2(i, xh3Var.getMessage().k, true, false));
            if (f != null) {
                if (am3Var.n2) {
                    am3Var.k3(xh3Var.getDialogId(), f.id, false, null);
                } else {
                    zr4.n(am3Var, -xh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(xh3 xh3Var) {
        zl3 zl3Var = this.c0;
        zl3Var.a.getClass();
        this.d0.E4(xh3Var, RecyclerView.S(xh3Var), 0.0f, zl3Var.d);
    }
}
