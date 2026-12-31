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
public final class rg1 implements tl1 {
    public final tg1 a;

    public rg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override
    public final e I() {
        return this.a.n;
    }

    @Override
    public final boolean T0(wl1 wl1Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        return vg1Var.U0(wl1Var, 0.0f, 0.0f);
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
    public final void g0(long j) {
        vg1 vg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            if (gg7.w1(vg1.u0(vg1Var)).C(bundle, vg1Var, null, null)) {
                vg1Var.presentFragment(new wu1(bundle), true);
            }
        } else if (j != zhf.h(vg1.v0(vg1Var)).e()) {
            Bundle i = dd8.i(j, "user_id");
            vg1Var.R0(i, j);
            ProfileActivity profileActivity = new ProfileActivity(i, null);
            profileActivity.V3(0);
            vg1Var.presentFragment(profileActivity);
        }
    }

    @Override
    public final void h0(kxb kxbVar) {
        Object obj;
        vg1 vg1Var = this.a.n;
        if (vg1Var.F0) {
            return;
        }
        if (vg1Var.D0.containsKey(kxbVar.link)) {
            obj = vg1Var.D0.get(kxbVar.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = vg1Var.getMessagesController().n1(-vg1Var.f.id);
            tLMethod.link = kxbVar.link;
            vg1Var.F0 = true;
            final boolean[] zArr = new boolean[1];
            bf bfVar = new bf(3, null, vg1Var.getParentActivity());
            bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    rg1.this.a.n.F0 = false;
                    zArr[0] = true;
                }
            });
            bfVar.r(300L);
            vg1Var.getConnectionsManager().bindRequestToGuid(vg1Var.getConnectionsManager().sendRequest(tLMethod, new gv0(this, kxbVar, zArr, bfVar, (byte) 2)), vg1.w0(vg1Var));
        } else if (obj instanceof smd) {
            vg1Var.m1((smd) obj, vg1Var.E0);
        } else {
            os2.v(null, 2131748549, j41.b0(vg1Var), 2131624098, 36);
        }
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void p(wl1 wl1Var) {
        vg1 vg1Var = this.a.n;
        z77 messageObject = wl1Var.getMessageObject();
        if (messageObject.D == 22) {
            ti1 ti1Var = new ti1(a());
            ti1Var.p0 = vg1Var;
            vg1Var.presentFragment(ti1Var);
            return;
        }
        PhotoViewer.q0().U1(null, vg1Var, null);
        TLRPC.PhotoSize y = le4.y(messageObject.p0, 640, false, null, false);
        if (y != null) {
            PhotoViewer.q0().l1(y.location, tq5.j(y, messageObject.k.action.photo), vg1Var.G0);
            return;
        }
        PhotoViewer.q0().m1(messageObject, null, 0L, 0L, 0L, vg1Var.G0);
    }

    @Override
    public final void z0(wl1 wl1Var) {
        vg1 vg1Var = this.a.n;
        if (vg1Var.w != null) {
            ViewParent parent = wl1Var.getParent();
            pv pvVar = vg1Var.w;
            if (parent == pvVar) {
                pvVar.getClass();
                int U = RecyclerView.U(wl1Var);
                if (U != -1) {
                    vg1Var.I.g(U);
                }
            }
        }
    }

    @Override
    public final void J0(wl1 wl1Var) {
    }

    @Override
    public final void k(wl1 wl1Var) {
    }

    @Override
    public final void o0(wl1 wl1Var) {
    }

    @Override
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override
    public final void l(wl1 wl1Var, String str) {
    }

    @Override
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f, float f2) {
    }
}
