package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class dh1 implements im1 {
    public final fh1 a;

    public dh1(fh1 fh1Var) {
        this.a = fh1Var;
    }

    @Override
    public final void A(long j) {
        ih1 ih1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (ij7.s1(ih1.o0(ih1Var)).C(bundle, ih1Var, null, null)) {
                ih1Var.presentFragment(new gw1(bundle), true);
            }
        } else if (j != wkc.h(ih1.p0(ih1Var)).e()) {
            Bundle k = a37.k(j, "user_id");
            ih1Var.K0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.J3(0);
            ih1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final void I(lm1 lm1Var) {
        ih1 ih1Var = this.a.n;
        if (ih1Var.w != null) {
            ViewParent parent = lm1Var.getParent();
            cv cvVar = ih1Var.w;
            if (parent == cvVar) {
                cvVar.getClass();
                int T = RecyclerView.T(lm1Var);
                if (T != -1) {
                    ih1Var.F.g(T);
                }
            }
        }
    }

    @Override
    public final boolean S(lm1 lm1Var, float f, float f2) {
        ih1 ih1Var = this.a.n;
        int i = ih1.R0;
        return ih1Var.N0(lm1Var, 0.0f, 0.0f);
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
    public final boolean m() {
        return true;
    }

    @Override
    public final void s(lm1 lm1Var) {
        ih1 ih1Var = this.a.n;
        xa7 messageObject = lm1Var.getMessageObject();
        if (messageObject.D == 22) {
            ij1 ij1Var = new ij1(a());
            ij1Var.m0 = ih1Var;
            ih1Var.presentFragment(ij1Var);
            return;
        }
        PhotoViewer.r0().T1(null, ih1Var, null);
        TLRPC.PhotoSize x = uf4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.r0().k1(x.location, qt5.i(x, messageObject.k.action.photo), ih1Var.D0);
            return;
        }
        PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, ih1Var.D0);
    }

    @Override
    public final e v() {
        return this.a.n;
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        ih1 ih1Var = this.a.n;
        if (ih1Var.C0) {
            return;
        }
        if (ih1Var.A0.containsKey(tL_chatInviteExported.link)) {
            obj = ih1Var.A0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = ih1Var.getMessagesController().j1(-ih1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            ih1Var.C0 = true;
            final boolean[] zArr = new boolean[1];
            de deVar = new de(3, null, ih1Var.getParentActivity());
            deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    dh1.this.a.n.C0 = false;
                    zArr[0] = true;
                }
            });
            deVar.r(300L);
            ih1Var.getConnectionsManager().bindRequestToGuid(ih1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new jv0(this, tL_chatInviteExported, zArr, deVar, (byte) 2)), ih1.q0(ih1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            ih1Var.f1((TLRPC.TL_messages_exportedChatInvite) obj, ih1Var.B0);
        } else {
            zu2.u(null, 2131748631, m41.b0(ih1Var), 2131624081, 36);
        }
    }

    @Override
    public final void F(lm1 lm1Var) {
    }

    @Override
    public final void L(lm1 lm1Var) {
    }

    @Override
    public final void n(lm1 lm1Var) {
    }

    @Override
    public final void o(lm1 lm1Var, String str) {
    }

    @Override
    public final void z(lm1 lm1Var, int i) {
    }

    @Override
    public final void M(vb2 vb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void O(lm1 lm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void p(lm1 lm1Var, int i, int i2) {
    }

    @Override
    public final void y(lm1 lm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
