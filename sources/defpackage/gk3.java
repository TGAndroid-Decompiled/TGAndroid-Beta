package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gk3 extends mm3 {
    public final am3 c0;
    public final bm3 d0;

    public gk3(bm3 bm3Var, bm3 bm3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, am3 am3Var) {
        super(bm3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = bm3Var;
        this.c0 = am3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new at());
    }

    @Override
    public final void L() {
        int i;
        bm3 bm3Var = this.d0;
        de deVar = new de(3, null, bm3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bm3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = j07.j(0, "step");
            Boolean bool = bm3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            rj1 rj1Var = new rj1(j);
            rj1Var.v0 = new p(bm3Var, rj1Var, deVar, (byte) 8);
            bm3Var.presentFragment(rj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bm3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bm3Var.getUserConfig().e()} : new long[]{bm3Var.getUserConfig().e(), bm3Var.I});
            Boolean bool3 = bm3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            ki5 ki5Var = new ki5(bundle);
            ki5Var.Z = new yk3(bm3Var, deVar);
            bm3Var.presentFragment(ki5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        xi7.s1(i).H3(null, user, null, 0, null, false, false);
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
        int i2 = am3.M;
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        bm3 bm3Var = this.d0;
        if (bm3Var.T0 == 15) {
            t7 t7Var = bm3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(yh3 yh3Var) {
        int i;
        if (yh3Var.getMessage() != null) {
            bm3 bm3Var = this.d0;
            i = ((e) bm3Var).currentAccount;
            TLRPC.TL_forumTopic f = bm3Var.getMessagesController().j4.f(-yh3Var.getDialogId(), pa7.c2(i, yh3Var.getMessage().k, true, false));
            if (f != null) {
                if (bm3Var.n2) {
                    bm3Var.j3(yh3Var.getDialogId(), f.id, false, null);
                } else {
                    bs4.n(bm3Var, -yh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(yh3 yh3Var) {
        am3 am3Var = this.c0;
        am3Var.a.getClass();
        this.d0.D4(yh3Var, RecyclerView.S(yh3Var), 0.0f, am3Var.d);
    }
}
