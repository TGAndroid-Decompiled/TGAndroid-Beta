package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class tf1 implements cl1 {
    public final vf1 a;

    public tf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override
    public final void I(long j) {
        yf1 yf1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (ef7.s1(yf1.m0(yf1Var)).C(bundle, yf1Var, null, null)) {
                yf1Var.presentFragment(new cv1(bundle), true);
            }
        } else if (j != wec.h(yf1.n0(yf1Var)).e()) {
            Bundle k = uv6.k(j, "user_id");
            yf1Var.I0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.x3(0);
            yf1Var.presentFragment(profileActivity);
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
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i0(fl1 fl1Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        return yf1Var.L0(fl1Var, 0.0f, 0.0f);
    }

    @Override
    public final void o(fl1 fl1Var) {
        yf1 yf1Var = this.a.n;
        a77 messageObject = fl1Var.getMessageObject();
        if (messageObject.D == 22) {
            yh1 yh1Var = new yh1(a());
            yh1Var.m0 = yf1Var;
            yf1Var.presentFragment(yh1Var);
            return;
        }
        PhotoViewer.r0().T1(null, yf1Var, null);
        TLRPC.PhotoSize x = zc4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, mp5.i(x, messageObject.k.action.photo), yf1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yf1Var.D0);
    }

    @Override
    public final e w() {
        return this.a.n;
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        yf1 yf1Var = this.a.n;
        if (yf1Var.C0) {
            return;
        }
        if (yf1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = yf1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = yf1Var.getMessagesController().j1(-yf1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            yf1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            id idVar = new id(3, null, yf1Var.getParentActivity());
            idVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    tf1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            idVar.q(300L);
            yf1Var.getConnectionsManager().bindRequestToGuid(yf1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new au0(this, tL_chatInviteExported, zArr, idVar, (byte) 2)), yf1.o0(yf1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            yf1Var.d1((TLRPC.TL_messages_exportedChatInvite) obj, yf1Var.B0);
        } else {
            ls2.u(null, 2131748659, e31.b0(yf1Var), 2131624080, 36);
        }
    }

    @Override
    public final void J(fl1 fl1Var) {
    }

    @Override
    public final void X(fl1 fl1Var) {
    }

    @Override
    public final void j(fl1 fl1Var) {
    }

    @Override
    public final void B(fl1 fl1Var, int i) {
    }

    @Override
    public final void l(fl1 fl1Var, String str) {
    }

    @Override
    public final void f0(fl1 fl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void n(fl1 fl1Var, int i, int i2) {
    }

    @Override
    public final void r(fl1 fl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void y(fl1 fl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
