package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ch1 implements mm1 {
    public final eh1 a;

    public ch1(eh1 eh1Var) {
        this.a = eh1Var;
    }

    @Override
    public final void H(long j) {
        hh1 hh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (xi7.s1(hh1.n0(hh1Var)).C(bundle, hh1Var, null, null)) {
                hh1Var.presentFragment(new kw1(bundle), true);
            }
        } else if (j != njc.h(hh1.o0(hh1Var)).e()) {
            Bundle k = j07.k(j, "user_id");
            hh1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.I3(0);
            hh1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override
    public final boolean b0(pm1 pm1Var, float f, float f2) {
        hh1 hh1Var = this.a.n;
        int i = hh1.R0;
        return hh1Var.M0(pm1Var, 0.0f, 0.0f);
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void n(pm1 pm1Var) {
        hh1 hh1Var = this.a.n;
        pa7 messageObject = pm1Var.getMessageObject();
        if (messageObject.D == 22) {
            hj1 hj1Var = new hj1(a());
            hj1Var.m0 = hh1Var;
            hh1Var.presentFragment(hj1Var);
            return;
        }
        PhotoViewer.r0().T1(null, hh1Var, null);
        TLRPC.PhotoSize x = hf4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, ws5.i(x, messageObject.k.action.photo), hh1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, hh1Var.D0);
    }

    @Override
    public final e v() {
        return this.a.n;
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        hh1 hh1Var = this.a.n;
        if (hh1Var.C0) {
            return;
        }
        if (hh1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = hh1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = hh1Var.getMessagesController().j1(-hh1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            hh1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            de deVar = new de(3, null, hh1Var.getParentActivity());
            deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ch1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            deVar.r(300L);
            hh1Var.getConnectionsManager().bindRequestToGuid(hh1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new jv0(this, tL_chatInviteExported, zArr, deVar, (byte) 2)), hh1.p0(hh1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            hh1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, hh1Var.B0);
        } else {
            lu2.u(null, 2131748648, m41.b0(hh1Var), 2131624081, 36);
        }
    }

    @Override
    public final void I(pm1 pm1Var) {
    }

    @Override
    public final void W(pm1 pm1Var) {
    }

    @Override
    public final void h(pm1 pm1Var) {
    }

    @Override
    public final void B(pm1 pm1Var, int i) {
    }

    @Override
    public final void j(pm1 pm1Var, String str) {
    }

    @Override
    public final void a0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void l(pm1 pm1Var, int i, int i2) {
    }

    @Override
    public final void p(pm1 pm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void x(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
