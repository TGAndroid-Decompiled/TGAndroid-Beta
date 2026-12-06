package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ck3 extends im3 {
    public final wl3 c0;
    public final xl3 d0;

    public ck3(xl3 xl3Var, xl3 xl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, wl3 wl3Var) {
        super(xl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = xl3Var;
        this.c0 = wl3Var;
    }

    @Override
    public final void K() {
        this.d0.presentFragment(new us());
    }

    @Override
    public final void L() {
        int i;
        xl3 xl3Var = this.d0;
        wd wdVar = new wd(3, null, xl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = xl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = ez6.j(0, "step");
            Boolean bool = xl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            nj1 nj1Var = new nj1(j);
            nj1Var.v0 = new p(xl3Var, nj1Var, wdVar, (byte) 8);
            xl3Var.presentFragment(nj1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = xl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{xl3Var.getUserConfig().e()} : new long[]{xl3Var.getUserConfig().e(), xl3Var.I});
            Boolean bool3 = xl3Var.H.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            gh5 gh5Var = new gh5(bundle);
            gh5Var.Z = new uk3(xl3Var, wdVar);
            xl3Var.presentFragment(gh5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        qh7.s1(xl3.e2(this.d0)).H3(null, user, null, 0, null, false, false);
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
        int i2 = wl3.M;
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
        xl3 xl3Var = this.d0;
        if (xl3Var.T0 == 15) {
            t7 t7Var = xl3Var.k0;
            if (this.V) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(sh3 sh3Var) {
        if (sh3Var.getMessage() != null) {
            xl3 xl3Var = this.d0;
            TLRPC.TL_forumTopic f = xl3Var.getMessagesController().j4.f(-sh3Var.getDialogId(), k97.c2(xl3.d2(xl3Var), sh3Var.getMessage().k, true, false));
            if (f != null) {
                if (xl3Var.n2) {
                    xl3Var.j3(sh3Var.getDialogId(), f.id, false, null);
                } else {
                    vr4.n(xl3Var, -sh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override
    public final void w(sh3 sh3Var) {
        wl3 wl3Var = this.c0;
        wl3Var.a.getClass();
        this.d0.D4(sh3Var, RecyclerView.S(sh3Var), 0.0f, wl3Var.d);
    }
}
