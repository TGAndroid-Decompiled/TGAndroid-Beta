package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class poa implements Runnable {
    public final byte a;
    public final rsa b;

    public poa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                rsaVar.j0();
                return;
            case 1:
                rsaVar.u2 = (int) rsaVar.S0.c(rsa.A2);
                rsaVar.p();
                if (rsaVar.b0 != null) {
                    rsaVar.K1();
                }
                lra[] lraVarArr = rsaVar.n0;
                if (lraVarArr != null) {
                    for (lra lraVar : lraVarArr) {
                        if (lraVar != null) {
                            int paddingTop = lraVar.h.getPaddingTop();
                            upa upaVar = lraVar.h;
                            int paddingLeft = upaVar.getPaddingLeft();
                            int V = rsaVar.V(lraVar.F);
                            int paddingRight = lraVar.h.getPaddingRight();
                            upa upaVar2 = lraVar.h;
                            int U = rsaVar.U(rsaVar.w0());
                            upaVar2.j3 = U;
                            upaVar.setPadding(paddingLeft, V, paddingRight, U);
                            bm.K(lraVar.h, new toa(lraVar, paddingTop - lraVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                rsaVar.setVisibleHeight(rsaVar.S1);
                return;
            case 3:
                dk.P(rsaVar.getContext(), rsaVar.y1, rsaVar.I1, new roa(rsaVar));
                return;
            case 4:
                Bundle j = e37.j(2, "type");
                j.putLong("dialog_id", -rsaVar.g1.id);
                xs6 xs6Var = new xs6(j, null);
                xs6Var.c = rsaVar.g1;
                rsaVar.y1.presentFragment(xs6Var);
                return;
            case 5:
                e eVar = rsaVar.y1;
                xlb D = xlb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = rsaVar.m1;
                String currentLang = rsaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                rsaVar.a0.f();
                return;
            case 7:
                lpa lpaVar = rsaVar.a0;
                if (lpaVar.d()) {
                    lpaVar.h();
                    return;
                } else {
                    lpaVar.f();
                    return;
                }
            case 8:
                lpa lpaVar2 = rsaVar.a0;
                lpaVar2.b(lpaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = rsaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                return;
            case 10:
                e eVar3 = rsaVar.y1;
                try {
                    qy6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = qy6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = rsaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new y0a(rsaVar, f, (byte) 7));
                return;
            case 12:
                mpa mpaVar = rsaVar.b0;
                mpaVar.getClass();
                mpaVar.i(new p29(mpaVar, (byte) 1), null);
                return;
            case 13:
                rsaVar.b0.setReordering(true);
                return;
            case 14:
                if (!rsaVar.q0()) {
                    rsaVar.H1();
                    return;
                }
                return;
            default:
                rsaVar.p1(false);
                cva cvaVar = rsaVar.I;
                if (cvaVar != null) {
                    cvaVar.x(true);
                } else {
                    rsaVar.H.r(true);
                }
                rsaVar.d1 = 0;
                return;
        }
    }
}
