package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class pi1 implements wn1 {
    public final ri1 a;

    public pi1(ri1 ri1Var) {
        this.a = ri1Var;
    }

    @Override
    public final boolean Y0(zn1 zn1Var, float f, float f2) {
        ui1 ui1Var = this.a.n;
        int i = ui1.U0;
        return ui1Var.U0(zn1Var, 0.0f, 0.0f);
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
    public final void c0(long j) {
        ui1 ui1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (kq7.w1(ui1.v0(ui1Var)).C(bundle, ui1Var, null, null)) {
                ui1Var.presentFragment(new rx1(bundle), true);
            }
        } else if (j != mfe.h(ui1.w0(ui1Var)).e()) {
            Bundle j2 = qz6.j(j, "user_id");
            ui1Var.R0(j2, j);
            ProfileActivity profileActivity = new ProfileActivity(j2, null);
            profileActivity.V3(0);
            ui1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void p(zn1 zn1Var) {
        ui1 ui1Var = this.a.n;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject.D == 22) {
            uk1 uk1Var = new uk1(a());
            uk1Var.p0 = ui1Var;
            ui1Var.presentFragment(uk1Var);
            return;
        }
        PhotoViewer.s0().U1(null, ui1Var, null);
        TLRPC.PhotoSize y = hk4.y(messageObject.p0, 640, false, null, false);
        if (y != null) {
            PhotoViewer.s0().l1(y.location, oz5.i(y, messageObject.k.action.photo), ui1Var.G0);
            return;
        }
        PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, ui1Var.G0);
    }

    @Override
    public final void w0(zn1 zn1Var) {
        ui1 ui1Var = this.a.n;
        if (ui1Var.w != null) {
            ViewParent parent = zn1Var.getParent();
            cw cwVar = ui1Var.w;
            if (parent == cwVar) {
                cwVar.getClass();
                int U = RecyclerView.U(zn1Var);
                if (U != -1) {
                    ui1Var.I.g(U);
                }
            }
        }
    }

    @Override
    public final e y() {
        return this.a.n;
    }

    @Override
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        ui1 ui1Var = this.a.n;
        if (ui1Var.F0) {
            return;
        }
        if (ui1Var.D0.containsKey(tL_chatInviteExported.link)) {
            obj = ui1Var.D0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = ui1Var.getMessagesController().n1(-ui1Var.f.id);
            tLMethod.link = tL_chatInviteExported.link;
            ui1Var.F0 = true;
            final boolean[] zArr = new boolean[1];
            df dfVar = new df(3, null, ui1Var.getParentActivity());
            dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    pi1.this.a.n.F0 = false;
                    zArr[0] = true;
                }
            });
            dfVar.r(300L);
            ui1Var.getConnectionsManager().bindRequestToGuid(ui1Var.getConnectionsManager().sendRequest(tLMethod, new rw0(this, tL_chatInviteExported, zArr, dfVar, (byte) 2)), ui1.x0(ui1Var));
        } else if (obj instanceof slc) {
            ui1Var.m1((slc) obj, ui1Var.E0);
        } else {
            sw2.v(null, 2131748552, x51.b0(ui1Var), 2131624098, 36);
        }
    }

    @Override
    public final void h0(zn1 zn1Var) {
    }

    @Override
    public final void k(zn1 zn1Var) {
    }

    @Override
    public final void x0(zn1 zn1Var) {
    }

    @Override
    public final void G(zn1 zn1Var, int i) {
    }

    @Override
    public final void m(zn1 zn1Var, String str) {
    }

    @Override
    public final void A0(rd2 rd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void X0(zn1 zn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void o(zn1 zn1Var, int i, int i2) {
    }

    @Override
    public final void D(zn1 zn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
