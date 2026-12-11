package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ah1 implements jm1 {
    public final ch1 a;

    public ah1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override
    public final void H(long j) {
        fh1 fh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (li7.s1(fh1.o0(fh1Var)).C(bundle, fh1Var, null, null)) {
                fh1Var.presentFragment(new hw1(bundle), true);
            }
        } else if (j != djc.h(fh1.p0(fh1Var)).e()) {
            Bundle k = xz6.k(j, "user_id");
            fh1Var.K0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.J3(0);
            fh1Var.presentFragment(profileActivity);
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
    public final boolean e0(mm1 mm1Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        return fh1Var.N0(mm1Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void m(mm1 mm1Var) {
        fh1 fh1Var = this.a.n;
        ca7 messageObject = mm1Var.getMessageObject();
        if (messageObject.D == 22) {
            fj1 fj1Var = new fj1(a());
            fj1Var.m0 = fh1Var;
            fh1Var.presentFragment(fj1Var);
            return;
        }
        PhotoViewer.r0().T1(null, fh1Var, null);
        TLRPC.PhotoSize x = gf4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, vs5.i(x, messageObject.k.action.photo), fh1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, fh1Var.D0);
    }

    @Override
    public final e v() {
        return this.a.n;
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        fh1 fh1Var = this.a.n;
        if (fh1Var.C0) {
            return;
        }
        if (fh1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = fh1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = fh1Var.getMessagesController().j1(-fh1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            fh1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            ce ceVar = new ce(3, null, fh1Var.getParentActivity());
            ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ah1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            ceVar.r(300L);
            fh1Var.getConnectionsManager().bindRequestToGuid(fh1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new jv0(this, tL_chatInviteExported, zArr, ceVar, (byte) 2)), fh1.q0(fh1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            fh1Var.f1((TLRPC.TL_messages_exportedChatInvite) obj, fh1Var.B0);
        } else {
            ku2.u(null, 2131748640, m41.b0(fh1Var), 2131624081, 36);
        }
    }

    @Override
    public final void I(mm1 mm1Var) {
    }

    @Override
    public final void W(mm1 mm1Var) {
    }

    @Override
    public final void h(mm1 mm1Var) {
    }

    @Override
    public final void A(mm1 mm1Var, int i) {
    }

    @Override
    public final void j(mm1 mm1Var, String str) {
    }

    @Override
    public final void a0(mm1 mm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void l(mm1 mm1Var, int i, int i2) {
    }

    @Override
    public final void p(mm1 mm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void x(mm1 mm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
