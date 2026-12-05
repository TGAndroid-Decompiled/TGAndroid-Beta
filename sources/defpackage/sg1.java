package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class sg1 implements bm1 {
    public final ug1 a;

    public sg1(ug1 ug1Var) {
        this.a = ug1Var;
    }

    @Override
    public final void I(long j) {
        xg1 xg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (kh7.s1(xg1.n0(xg1Var)).C(bundle, xg1Var, null, null)) {
                xg1Var.presentFragment(new bw1(bundle), true);
            }
        } else if (j != nic.h(xg1.o0(xg1Var)).e()) {
            Bundle k = wx6.k(j, "user_id");
            xg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.y3(0);
            xg1Var.presentFragment(profileActivity);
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
    public final boolean i0(em1 em1Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        return xg1Var.M0(em1Var, 0.0f, 0.0f);
    }

    @Override
    public final void n(em1 em1Var) {
        xg1 xg1Var = this.a.n;
        e97 messageObject = em1Var.getMessageObject();
        if (messageObject.D == 22) {
            xi1 xi1Var = new xi1(a());
            xi1Var.m0 = xg1Var;
            xg1Var.presentFragment(xi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, xg1Var, null);
        TLRPC.PhotoSize x = ze4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, lr5.i(x, messageObject.k.action.photo), xg1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, xg1Var.D0);
    }

    @Override
    public final e w() {
        return this.a.n;
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        xg1 xg1Var = this.a.n;
        if (xg1Var.C0) {
            return;
        }
        if (xg1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = xg1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = xg1Var.getMessagesController().j1(-xg1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            xg1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            qd qdVar = new qd(3, null, xg1Var.getParentActivity());
            qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    sg1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            qdVar.q(300L);
            xg1Var.getConnectionsManager().bindRequestToGuid(xg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new zu0(this, tL_chatInviteExported, zArr, qdVar, (byte) 2)), xg1.p0(xg1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            xg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, xg1Var.B0);
        } else {
            zt2.u(null, 2131748656, c41.b0(xg1Var), 2131624080, 36);
        }
    }

    @Override
    public final void J(em1 em1Var) {
    }

    @Override
    public final void b0(em1 em1Var) {
    }

    @Override
    public final void i(em1 em1Var) {
    }

    @Override
    public final void C(em1 em1Var, int i) {
    }

    @Override
    public final void k(em1 em1Var, String str) {
    }

    @Override
    public final void f0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void m(em1 em1Var, int i, int i2) {
    }

    @Override
    public final void q(em1 em1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void y(em1 em1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
