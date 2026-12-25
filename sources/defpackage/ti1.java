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
public final class ti1 implements ao1 {
    public final vi1 a;

    public ti1(vi1 vi1Var) {
        this.a = vi1Var;
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        yi1 yi1Var = this.a.n;
        if (yi1Var.F0) {
            return;
        }
        if (yi1Var.D0.containsKey(tL_chatInviteExported.link)) {
            obj = yi1Var.D0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLMethod_messages_getExportedChatInvite tLMethod_messages_getExportedChatInvite = new TLMethod_messages_getExportedChatInvite();
            tLMethod_messages_getExportedChatInvite.peer = yi1Var.getMessagesController().n1(-yi1Var.f.id);
            tLMethod_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            yi1Var.F0 = true;
            final boolean[] zArr = new boolean[1];
            ef efVar = new ef(3, null, yi1Var.getParentActivity());
            efVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ti1.this.a.n.F0 = false;
                    zArr[0] = true;
                }
            });
            efVar.r(300L);
            yi1Var.getConnectionsManager().bindRequestToGuid(yi1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvite, new vw0(this, tL_chatInviteExported, zArr, efVar, (byte) 2)), yi1.x0(yi1Var));
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            yi1Var.m1((TLRPC.TL_messages_exportedChatInvite) obj, yi1Var.E0);
        } else {
            yw2.v(null, 2131748552, b61.b0(yi1Var), 2131624098, 36);
        }
    }

    @Override
    public final boolean X0(do1 do1Var, float f, float f2) {
        yi1 yi1Var = this.a.n;
        int i = yi1.U0;
        return yi1Var.U0(do1Var, 0.0f, 0.0f);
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
    public final boolean f() {
        return true;
    }

    @Override
    public final void p0(long j) {
        yi1 yi1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (cq7.w1(yi1.v0(yi1Var)).C(bundle, yi1Var, null, null)) {
                yi1Var.presentFragment(new wx1(bundle), true);
            }
        } else if (j != yuc.h(yi1.w0(yi1Var)).e()) {
            Bundle j2 = jz6.j(j, "user_id");
            yi1Var.R0(j2, j);
            ProfileActivity profileActivity = new ProfileActivity(j2, null);
            profileActivity.V3(0);
            yi1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final void r(do1 do1Var) {
        yi1 yi1Var = this.a.n;
        qh7 messageObject = do1Var.getMessageObject();
        if (messageObject.D == 22) {
            yk1 yk1Var = new yk1(a());
            yk1Var.p0 = yi1Var;
            yi1Var.presentFragment(yk1Var);
            return;
        }
        PhotoViewer.r0().U1(null, yi1Var, null);
        TLRPC.PhotoSize y = mk4.y(messageObject.p0, 640, false, null, false);
        if (y != null) {
            PhotoViewer.r0().l1(y.location, tz5.i(y, messageObject.k.action.photo), yi1Var.G0);
            return;
        }
        PhotoViewer.r0().m1(messageObject, null, 0L, 0L, 0L, yi1Var.G0);
    }

    @Override
    public final e x() {
        return this.a.n;
    }

    @Override
    public final void y0(do1 do1Var) {
        yi1 yi1Var = this.a.n;
        if (yi1Var.w != null) {
            ViewParent parent = do1Var.getParent();
            ew ewVar = yi1Var.w;
            if (parent == ewVar) {
                ewVar.getClass();
                int U = RecyclerView.U(do1Var);
                if (U != -1) {
                    yi1Var.I.g(U);
                }
            }
        }
    }

    @Override
    public final void A0(do1 do1Var) {
    }

    @Override
    public final void l(do1 do1Var) {
    }

    @Override
    public final void t0(do1 do1Var) {
    }

    @Override
    public final void L(do1 do1Var, int i) {
    }

    @Override
    public final void n(do1 do1Var, String str) {
    }

    @Override
    public final void C0(yd2 yd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void M0(do1 do1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void p(do1 do1Var, int i, int i2) {
    }

    @Override
    public final void K(do1 do1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
