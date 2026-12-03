package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class tg1 implements cm1 {
    public final vg1 a;

    public tg1(vg1 vg1Var) {
        this.a = vg1Var;
    }

    @Override
    public final void I(long j) {
        yg1 yg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (ah7.s1(yg1.n0(yg1Var)).C(bundle, yg1Var, null, null)) {
                yg1Var.presentFragment(new cw1(bundle), true);
            }
        } else if (j != ygc.h(yg1.o0(yg1Var)).e()) {
            Bundle k = x07.k(j, "user_id");
            yg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.y3(0);
            yg1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final boolean i0(fm1 fm1Var, float f, float f2) {
        yg1 yg1Var = this.a.n;
        int i = yg1.R0;
        return yg1Var.M0(fm1Var, 0.0f, 0.0f);
    }

    @Override
    public final void n(fm1 fm1Var) {
        yg1 yg1Var = this.a.n;
        u87 messageObject = fm1Var.getMessageObject();
        if (messageObject.D == 22) {
            yi1 yi1Var = new yi1(a());
            yi1Var.m0 = yg1Var;
            yg1Var.presentFragment(yi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, yg1Var, null);
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, er5.i(x, messageObject.k.action.photo), yg1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yg1Var.D0);
    }

    @Override
    public final e w() {
        return this.a.n;
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        yg1 yg1Var = this.a.n;
        if (yg1Var.C0) {
            return;
        }
        if (yg1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = yg1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = yg1Var.getMessagesController().j1(-yg1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            yg1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            qd qdVar = new qd(3, null, yg1Var.getParentActivity());
            qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    tg1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            qdVar.q(300L);
            yg1Var.getConnectionsManager().bindRequestToGuid(yg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new zu0(this, tL_chatInviteExported, zArr, qdVar, (byte) 2)), yg1.p0(yg1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            yg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, yg1Var.B0);
        } else {
            zt2.v(null, 2131748656, c41.b0(yg1Var), 2131624080, 36);
        }
    }

    @Override
    public final void J(fm1 fm1Var) {
    }

    @Override
    public final void b0(fm1 fm1Var) {
    }

    @Override
    public final void i(fm1 fm1Var) {
    }

    @Override
    public final void C(fm1 fm1Var, int i) {
    }

    @Override
    public final void k(fm1 fm1Var, String str) {
    }

    @Override
    public final void f0(fm1 fm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void m(fm1 fm1Var, int i, int i2) {
    }

    @Override
    public final void q(fm1 fm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void y(fm1 fm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
