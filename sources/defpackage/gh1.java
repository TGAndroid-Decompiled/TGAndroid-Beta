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
public final class gh1 implements mm1 {
    public final ih1 a;

    public gh1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    @Override
    public final e B() {
        return this.a.n;
    }

    @Override
    public final boolean L0(pm1 pm1Var, float f, float f2) {
        kh1 kh1Var = this.a.n;
        int i = kh1.U0;
        return kh1Var.U0(pm1Var, 0.0f, 0.0f);
    }

    @Override
    public final void V(long j) {
        kh1 kh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (mk7.w1(kh1.v0(kh1Var)).C(bundle, kh1Var, null, null)) {
                kh1Var.presentFragment(new yv1(bundle), true);
            }
        } else if (j != t9f.h(kh1.w0(kh1Var)).e()) {
            Bundle k = zt6.k(j, "user_id");
            kh1Var.R0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.V3(0);
            kh1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final void Z(o2c o2cVar) {
        Object obj;
        kh1 kh1Var = this.a.n;
        if (kh1Var.F0) {
            return;
        }
        if (kh1Var.D0.containsKey(o2cVar.link)) {
            obj = kh1Var.D0.get(o2cVar.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kh1Var.getMessagesController().n1(-kh1Var.f.id);
            tLMethod.link = o2cVar.link;
            kh1Var.F0 = true;
            final boolean[] zArr = new boolean[1];
            ze zeVar = new ze(3, null, kh1Var.getParentActivity());
            zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    gh1.this.a.n.F0 = false;
                    zArr[0] = true;
                }
            });
            zeVar.r(300L);
            kh1Var.getConnectionsManager().bindRequestToGuid(kh1Var.getConnectionsManager().sendRequest(tLMethod, new rv0(this, o2cVar, zArr, zeVar, (byte) 2)), kh1.x0(kh1Var));
        } else if (obj instanceof led) {
            kh1Var.m1((led) obj, kh1Var.E0);
        } else {
            eu2.v(null, 2131748549, v41.b0(kh1Var), 2131624098, 36);
        }
    }

    @Override
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override
    public final long b() {
        return 0L;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final void q(pm1 pm1Var) {
        kh1 kh1Var = this.a.n;
        dc7 messageObject = pm1Var.getMessageObject();
        if (messageObject.D == 22) {
            kj1 kj1Var = new kj1(a());
            kj1Var.p0 = kh1Var;
            kh1Var.presentFragment(kj1Var);
            return;
        }
        PhotoViewer.s0().U1(null, kh1Var, null);
        TLRPC.PhotoSize y = pg4.y(messageObject.p0, 640, false, null, false);
        if (y != null) {
            PhotoViewer.s0().l1(y.location, au5.i(y, messageObject.k.action.photo), kh1Var.G0);
            return;
        }
        PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, kh1Var.G0);
    }

    @Override
    public final void t0(pm1 pm1Var) {
        kh1 kh1Var = this.a.n;
        if (kh1Var.w != null) {
            ViewParent parent = pm1Var.getParent();
            ov ovVar = kh1Var.w;
            if (parent == ovVar) {
                ovVar.getClass();
                int U = RecyclerView.U(pm1Var);
                if (U != -1) {
                    kh1Var.I.g(U);
                }
            }
        }
    }

    @Override
    public final void A0(pm1 pm1Var) {
    }

    @Override
    public final void i0(pm1 pm1Var) {
    }

    @Override
    public final void k(pm1 pm1Var) {
    }

    @Override
    public final void M(pm1 pm1Var, int i) {
    }

    @Override
    public final void m(pm1 pm1Var, String str) {
    }

    @Override
    public final void E0(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void K0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void o(pm1 pm1Var, int i, int i2) {
    }

    @Override
    public final void D(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
