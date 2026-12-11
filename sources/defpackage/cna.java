package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cna implements Runnable {
    public final byte a;
    public final era b;

    public cna(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.j0();
                return;
            case 1:
                eraVar.u2 = (int) eraVar.S0.c(era.A2);
                eraVar.p();
                if (eraVar.b0 != null) {
                    eraVar.K1();
                }
                ypa[] ypaVarArr = eraVar.n0;
                if (ypaVarArr != null) {
                    for (ypa ypaVar : ypaVarArr) {
                        if (ypaVar != null) {
                            int paddingTop = ypaVar.h.getPaddingTop();
                            hoa hoaVar = ypaVar.h;
                            int paddingLeft = hoaVar.getPaddingLeft();
                            int V = eraVar.V(ypaVar.F);
                            int paddingRight = ypaVar.h.getPaddingRight();
                            hoa hoaVar2 = ypaVar.h;
                            int U = eraVar.U(eraVar.w0());
                            hoaVar2.j3 = U;
                            hoaVar.setPadding(paddingLeft, V, paddingRight, U);
                            am.K(ypaVar.h, new gna(ypaVar, paddingTop - ypaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                eraVar.setVisibleHeight(eraVar.S1);
                return;
            case 3:
                ck.P(eraVar.getContext(), eraVar.y1, eraVar.I1, new ena(eraVar));
                return;
            case 4:
                Bundle j = xz6.j(2, "type");
                j.putLong("dialog_id", -eraVar.g1.id);
                zr6 zr6Var = new zr6(j, null);
                zr6Var.c = eraVar.g1;
                eraVar.y1.presentFragment(zr6Var);
                return;
            case 5:
                e eVar = eraVar.y1;
                bkb D = bkb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = eraVar.m1;
                String currentLang = eraVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                eraVar.a0.f();
                return;
            case 7:
                zna znaVar = eraVar.a0;
                if (znaVar.d()) {
                    znaVar.h();
                    return;
                } else {
                    znaVar.f();
                    return;
                }
            case 8:
                zna znaVar2 = eraVar.a0;
                znaVar2.b(znaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = eraVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new hw1(bundle), true);
                return;
            case 10:
                e eVar3 = eraVar.y1;
                try {
                    rx6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = rx6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = eraVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ck.r(eVar4, false, null, f, false, true, false, true, new n4a(eraVar, f, (byte) 6));
                return;
            case 12:
                aoa aoaVar = eraVar.b0;
                aoaVar.getClass();
                aoaVar.i(new i19(aoaVar, (byte) 1), null);
                return;
            case 13:
                eraVar.b0.setReordering(true);
                return;
            case 14:
                if (!eraVar.q0()) {
                    eraVar.H1();
                    return;
                }
                return;
            default:
                eraVar.p1(false);
                qta qtaVar = eraVar.I;
                if (qtaVar != null) {
                    qtaVar.x(true);
                } else {
                    eraVar.H.s(true);
                }
                eraVar.d1 = 0;
                return;
        }
    }
}
