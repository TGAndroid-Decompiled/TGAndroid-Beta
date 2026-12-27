package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class eo3 extends kq3 {
    public final yp3 f0;
    public final zp3 g0;

    public eo3(zp3 zp3Var, zp3 zp3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, yp3 yp3Var) {
        super(zp3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = zp3Var;
        this.f0 = yp3Var;
    }

    @Override
    public final void K() {
        this.g0.presentFragment(new bu());
    }

    @Override
    public final void L() {
        int i;
        zp3 zp3Var = this.g0;
        df dfVar = new df(3, null, zp3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = zp3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i2 = de9.i(0, "step");
            Boolean bool = zp3Var.K.has_username;
            if (bool != null) {
                i2.putBoolean("forcePublic", bool.booleanValue());
            }
            fl1 fl1Var = new fl1(i2);
            fl1Var.x0 = new o(zp3Var, fl1Var, dfVar, (byte) 8);
            zp3Var.presentFragment(fl1Var);
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = zp3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{zp3Var.getUserConfig().e()} : new long[]{zp3Var.getUserConfig().e(), zp3Var.L});
            Boolean bool3 = zp3Var.K.forum;
            if (bool3 != null && bool3.booleanValue()) {
                i = 5;
            } else {
                i = 4;
            }
            bundle.putInt("chatType", i);
            bundle.putBoolean("canToggleTopics", false);
            ap5 ap5Var = new ap5(bundle);
            ap5Var.a0 = new wo3(zp3Var, dfVar);
            zp3Var.presentFragment(ap5Var);
        }
    }

    @Override
    public final void M(TLRPC.User user) {
        kq7.w1(zp3.m2(this.g0)).N3(null, user, null, 0, null, false, false);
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
        int i2 = yp3.P;
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        zp3 zp3Var = this.g0;
        if (zp3Var.W0 == 15) {
            t7 t7Var = zp3Var.n0;
            if (this.Y) {
                i = 8;
            } else {
                i = 0;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void o(vl3 vl3Var) {
        if (vl3Var.getMessage() != null) {
            zp3 zp3Var = this.g0;
            TLRPC.TL_forumTopic g = zp3Var.getMessagesController().m4.g(-vl3Var.getDialogId(), vh7.i2(zp3.l2(zp3Var), vl3Var.getMessage().k, true, false));
            if (g != null) {
                if (zp3Var.q2) {
                    zp3Var.r3(vl3Var.getDialogId(), g.id, false, null);
                } else {
                    jx4.m(zp3Var, -vl3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override
    public final void v(vl3 vl3Var) {
        yp3 yp3Var = this.f0;
        yp3Var.a.getClass();
        this.g0.L4(vl3Var, RecyclerView.U(vl3Var), 0.0f, yp3Var.d);
    }
}
