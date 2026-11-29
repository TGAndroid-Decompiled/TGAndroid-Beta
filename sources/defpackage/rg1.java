package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class rg1 implements am1 {
    public final tg1 a;

    public rg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override
    public final void I(long j) {
        wg1 wg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (ye7.t1(wg1.n0(wg1Var)).C(bundle, wg1Var, null, null)) {
                wg1Var.presentFragment(new zv1(bundle), true);
            }
        } else if (j != aec.h(wg1.o0(wg1Var)).e()) {
            Bundle k = ow6.k(j, "user_id");
            wg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.B3(0);
            wg1Var.presentFragment(profileActivity);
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
    public final boolean i0(dm1 dm1Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        return wg1Var.M0(dm1Var, 0.0f, 0.0f);
    }

    @Override
    public final void o(dm1 dm1Var) {
        wg1 wg1Var = this.a.n;
        s67 messageObject = dm1Var.getMessageObject();
        if (messageObject.D == 22) {
            wi1 wi1Var = new wi1(a());
            wi1Var.m0 = wg1Var;
            wg1Var.presentFragment(wi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, wg1Var, null);
        TLRPC.PhotoSize w = ad4.w(messageObject.p0, 640, false, null, false);
        if (w != null) {
            PhotoViewer.r0().k1(w.location, ep5.i(w, messageObject.k.action.photo), wg1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, wg1Var.D0);
    }

    @Override
    public final e w() {
        return this.a.n;
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        wg1 wg1Var = this.a.n;
        if (wg1Var.C0) {
            return;
        }
        if (wg1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = wg1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = wg1Var.getMessagesController().k1(-wg1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            wg1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            ie ieVar = new ie(3, null, wg1Var.getParentActivity());
            ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    rg1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            ieVar.q(300L);
            wg1Var.getConnectionsManager().bindRequestToGuid(wg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new av0(this, tL_chatInviteExported, zArr, ieVar, (byte) 2)), wg1.p0(wg1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            wg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, wg1Var.B0);
        } else {
            ht2.v(null, 2131748635, d41.b0(wg1Var), 2131624080, 36);
        }
    }

    @Override
    public final void J(dm1 dm1Var) {
    }

    @Override
    public final void X(dm1 dm1Var) {
    }

    @Override
    public final void j(dm1 dm1Var) {
    }

    @Override
    public final void C(dm1 dm1Var, int i) {
    }

    @Override
    public final void l(dm1 dm1Var, String str) {
    }

    @Override
    public final void f0(dm1 dm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void n(dm1 dm1Var, int i, int i2) {
    }

    @Override
    public final void r(dm1 dm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void y(dm1 dm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
