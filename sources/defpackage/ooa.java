package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ooa implements Runnable {
    public final byte a;
    public final qsa b;

    public ooa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                qsaVar.j0();
                return;
            case 1:
                qsaVar.u2 = (int) qsaVar.S0.c(qsa.A2);
                qsaVar.p();
                if (qsaVar.b0 != null) {
                    qsaVar.K1();
                }
                kra[] kraVarArr = qsaVar.n0;
                if (kraVarArr != null) {
                    for (kra kraVar : kraVarArr) {
                        if (kraVar != null) {
                            int paddingTop = kraVar.h.getPaddingTop();
                            tpa tpaVar = kraVar.h;
                            int paddingLeft = tpaVar.getPaddingLeft();
                            int V = qsaVar.V(kraVar.F);
                            int paddingRight = kraVar.h.getPaddingRight();
                            tpa tpaVar2 = kraVar.h;
                            int U = qsaVar.U(qsaVar.w0());
                            tpaVar2.j3 = U;
                            tpaVar.setPadding(paddingLeft, V, paddingRight, U);
                            bm.K(kraVar.h, new soa(kraVar, paddingTop - kraVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                qsaVar.setVisibleHeight(qsaVar.S1);
                return;
            case 3:
                dk.P(qsaVar.getContext(), qsaVar.y1, qsaVar.I1, new qoa(qsaVar));
                return;
            case 4:
                Bundle j = d37.j(2, "type");
                j.putLong("dialog_id", -qsaVar.g1.id);
                ws6 ws6Var = new ws6(j, null);
                ws6Var.c = qsaVar.g1;
                qsaVar.y1.presentFragment(ws6Var);
                return;
            case 5:
                e eVar = qsaVar.y1;
                ulb D = ulb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = qsaVar.m1;
                String currentLang = qsaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                qsaVar.a0.f();
                return;
            case 7:
                kpa kpaVar = qsaVar.a0;
                if (kpaVar.d()) {
                    kpaVar.h();
                    return;
                } else {
                    kpaVar.f();
                    return;
                }
            case 8:
                kpa kpaVar2 = qsaVar.a0;
                kpaVar2.b(kpaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = qsaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                return;
            case 10:
                e eVar3 = qsaVar.y1;
                try {
                    py6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = py6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = qsaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new x0a(qsaVar, f, (byte) 7));
                return;
            case 12:
                lpa lpaVar = qsaVar.b0;
                lpaVar.getClass();
                lpaVar.i(new o29(lpaVar, (byte) 1), null);
                return;
            case 13:
                qsaVar.b0.setReordering(true);
                return;
            case 14:
                if (!qsaVar.q0()) {
                    qsaVar.H1();
                    return;
                }
                return;
            default:
                qsaVar.p1(false);
                bva bvaVar = qsaVar.I;
                if (bvaVar != null) {
                    bvaVar.x(true);
                } else {
                    qsaVar.H.r(true);
                }
                qsaVar.d1 = 0;
                return;
        }
    }
}
