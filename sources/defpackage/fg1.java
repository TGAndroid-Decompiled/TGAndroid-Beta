package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class fg1 implements ol1 {
    public final hg1 a;

    public fg1(hg1 hg1Var) {
        this.a = hg1Var;
    }

    @Override
    public final void I(long j) {
        kg1 kg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (fg7.s1(kg1.m0(kg1Var)).C(bundle, kg1Var, null, null)) {
                kg1Var.presentFragment(new ov1(bundle), true);
            }
        } else if (j != bgc.h(kg1.n0(kg1Var)).e()) {
            Bundle k = sw6.k(j, "user_id");
            kg1Var.I0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.x3(0);
            kg1Var.presentFragment(profileActivity);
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
    public final boolean j0(rl1 rl1Var, float f, float f2) {
        kg1 kg1Var = this.a.n;
        int i = kg1.R0;
        return kg1Var.L0(rl1Var, 0.0f, 0.0f);
    }

    @Override
    public final void o(rl1 rl1Var) {
        kg1 kg1Var = this.a.n;
        a87 messageObject = rl1Var.getMessageObject();
        if (messageObject.D == 22) {
            ki1 ki1Var = new ki1(a());
            ki1Var.m0 = kg1Var;
            kg1Var.presentFragment(ki1Var);
            return;
        }
        PhotoViewer.r0().T1(null, kg1Var, null);
        TLRPC.PhotoSize x = vd4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, jq5.i(x, messageObject.k.action.photo), kg1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, kg1Var.D0);
    }

    @Override
    public final e w() {
        return this.a.n;
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        kg1 kg1Var = this.a.n;
        if (kg1Var.C0) {
            return;
        }
        if (kg1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = kg1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = kg1Var.getMessagesController().j1(-kg1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            kg1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            hd hdVar = new hd(3, null, kg1Var.getParentActivity());
            hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    fg1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            hdVar.q(300L);
            kg1Var.getConnectionsManager().bindRequestToGuid(kg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new mu0(this, tL_chatInviteExported, zArr, hdVar, (byte) 2)), kg1.o0(kg1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            kg1Var.d1((TLRPC.TL_messages_exportedChatInvite) obj, kg1Var.B0);
        } else {
            et2.u(null, 2131748659, p31.b0(kg1Var), 2131624080, 36);
        }
    }

    @Override
    public final void J(rl1 rl1Var) {
    }

    @Override
    public final void b0(rl1 rl1Var) {
    }

    @Override
    public final void i(rl1 rl1Var) {
    }

    @Override
    public final void C(rl1 rl1Var, int i) {
    }

    @Override
    public final void k(rl1 rl1Var, String str) {
    }

    @Override
    public final void g0(rl1 rl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void n(rl1 rl1Var, int i, int i2) {
    }

    @Override
    public final void r(rl1 rl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void y(rl1 rl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
