package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ah1 implements fm1 {
    public final ch1 a;

    public ah1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override
    public final void I(im1 im1Var) {
        fh1 fh1Var = this.a.n;
        if (fh1Var.w != null) {
            ViewParent parent = im1Var.getParent();
            cv cvVar = fh1Var.w;
            if (parent == cvVar) {
                cvVar.getClass();
                int U = RecyclerView.U(im1Var);
                if (U != -1) {
                    fh1Var.F.g(U);
                }
            }
        }
    }

    @Override
    public final boolean R(im1 im1Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        return fh1Var.N0(im1Var, 0.0f, 0.0f);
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
    public final boolean i() {
        return true;
    }

    @Override
    public final void n(im1 im1Var) {
        fh1 fh1Var = this.a.n;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject.D == 22) {
            fj1 fj1Var = new fj1(a());
            fj1Var.m0 = fh1Var;
            fh1Var.presentFragment(fj1Var);
            return;
        }
        PhotoViewer.s0().U1(null, fh1Var, null);
        TLRPC.PhotoSize y = uf4.y(messageObject.p0, 640, false, null, false);
        if (y != null) {
            PhotoViewer.s0().l1(y.location, gu5.i(y, messageObject.k.action.photo), fh1Var.D0);
            return;
        }
        PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, fh1Var.D0);
    }

    @Override
    public final e q() {
        return this.a.n;
    }

    @Override
    public final void s(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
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
            TLMethod_messages_getExportedChatInvite tLMethod_messages_getExportedChatInvite = new TLMethod_messages_getExportedChatInvite();
            tLMethod_messages_getExportedChatInvite.peer = fh1Var.getMessagesController().l1(-fh1Var.f.id);
            tLMethod_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            fh1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            de deVar = new de(3, null, fh1Var.getParentActivity());
            deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ah1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            deVar.r(300L);
            fh1Var.getConnectionsManager().bindRequestToGuid(fh1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvite, new fv0(this, tL_chatInviteExported, zArr, deVar, (byte) 2)), fh1.q0(fh1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            fh1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, fh1Var.B0);
        } else {
            xu2.u(null, 2131748582, j41.b0(fh1Var), 2131624082, 36);
        }
    }

    @Override
    public final void y(long j) {
        fh1 fh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (pk7.u1(fh1.n0(fh1Var)).C(bundle, fh1Var, null, null)) {
                fh1Var.presentFragment(new zv1(bundle), true);
            }
        } else if (j != znc.h(fh1.p0(fh1Var)).e()) {
            Bundle k = j47.k(j, "user_id");
            fh1Var.K0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.L3(0);
            fh1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final void A(im1 im1Var) {
    }

    @Override
    public final void J(im1 im1Var) {
    }

    @Override
    public final void j(im1 im1Var) {
    }

    @Override
    public final void l(im1 im1Var, String str) {
    }

    @Override
    public final void v(im1 im1Var, int i) {
    }

    @Override
    public final void M(ub2 ub2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void Q(im1 im1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void m(im1 im1Var, int i, int i2) {
    }

    @Override
    public final void u(im1 im1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
