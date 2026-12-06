package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nma implements Runnable {
    public final byte a;
    public final oqa b;

    public nma(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.j0();
                return;
            case 1:
                oqaVar.u2 = (int) oqaVar.S0.c(oqa.A2);
                oqaVar.p();
                if (oqaVar.b0 != null) {
                    oqaVar.K1();
                }
                jpa[] jpaVarArr = oqaVar.n0;
                if (jpaVarArr != null) {
                    for (jpa jpaVar : jpaVarArr) {
                        if (jpaVar != null) {
                            int paddingTop = jpaVar.h.getPaddingTop();
                            tna tnaVar = jpaVar.h;
                            int paddingLeft = tnaVar.getPaddingLeft();
                            int V = oqaVar.V(jpaVar.F);
                            int paddingRight = jpaVar.h.getPaddingRight();
                            tna tnaVar2 = jpaVar.h;
                            int U = oqaVar.U(oqaVar.w0());
                            tnaVar2.j3 = U;
                            tnaVar.setPadding(paddingLeft, V, paddingRight, U);
                            ul.K(jpaVar.h, new rma(jpaVar, paddingTop - jpaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                oqaVar.setVisibleHeight(oqaVar.S1);
                return;
            case 3:
                xj.P(oqaVar.getContext(), oqaVar.y1, oqaVar.I1, new pma(oqaVar));
                return;
            case 4:
                Bundle j = ez6.j(2, "type");
                j.putLong("dialog_id", -oqaVar.g1.id);
                vq6 vq6Var = new vq6(j, null);
                vq6Var.c = oqaVar.g1;
                oqaVar.y1.presentFragment(vq6Var);
                return;
            case 5:
                e eVar = oqaVar.y1;
                kjb D = kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = oqaVar.m1;
                String currentLang = oqaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                oqaVar.a0.f();
                return;
            case 7:
                lna lnaVar = oqaVar.a0;
                if (lnaVar.d()) {
                    lnaVar.h();
                    return;
                } else {
                    lnaVar.f();
                    return;
                }
            case 8:
                lna lnaVar2 = oqaVar.a0;
                lnaVar2.b(lnaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = oqaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                return;
            case 10:
                e eVar3 = oqaVar.y1;
                try {
                    yw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = yw6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = oqaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                xj.r(eVar4, false, null, f, false, true, false, true, new b7a(oqaVar, f, (byte) 5));
                return;
            case 12:
                mna mnaVar = oqaVar.b0;
                mnaVar.getClass();
                mnaVar.i(new k09(mnaVar, (byte) 1), null);
                return;
            case 13:
                oqaVar.b0.setReordering(true);
                return;
            case 14:
                if (!oqaVar.q0()) {
                    oqaVar.H1();
                    return;
                }
                return;
            default:
                oqaVar.p1(false);
                ata ataVar = oqaVar.I;
                if (ataVar != null) {
                    ataVar.x(true);
                } else {
                    oqaVar.H.s(true);
                }
                oqaVar.d1 = 0;
                return;
        }
    }
}
