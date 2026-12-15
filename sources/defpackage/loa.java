package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class loa implements Runnable {
    public final byte a;
    public final nsa b;

    public loa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.j0();
                return;
            case 1:
                nsaVar.u2 = (int) nsaVar.S0.c(nsa.A2);
                nsaVar.p();
                if (nsaVar.b0 != null) {
                    nsaVar.K1();
                }
                gra[] graVarArr = nsaVar.n0;
                if (graVarArr != null) {
                    for (gra graVar : graVarArr) {
                        if (graVar != null) {
                            int paddingTop = graVar.h.getPaddingTop();
                            qpa qpaVar = graVar.h;
                            int paddingLeft = qpaVar.getPaddingLeft();
                            int V = nsaVar.V(graVar.F);
                            int paddingRight = graVar.h.getPaddingRight();
                            qpa qpaVar2 = graVar.h;
                            int U = nsaVar.U(nsaVar.w0());
                            qpaVar2.j3 = U;
                            qpaVar.setPadding(paddingLeft, V, paddingRight, U);
                            bm.K(graVar.h, new poa(graVar, paddingTop - graVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                nsaVar.setVisibleHeight(nsaVar.S1);
                return;
            case 3:
                dk.P(nsaVar.getContext(), nsaVar.y1, nsaVar.I1, new noa(nsaVar));
                return;
            case 4:
                Bundle j = a37.j(2, "type");
                j.putLong("dialog_id", -nsaVar.g1.id);
                us6 us6Var = new us6(j, null);
                us6Var.c = nsaVar.g1;
                nsaVar.y1.presentFragment(us6Var);
                return;
            case 5:
                e eVar = nsaVar.y1;
                nlb D = nlb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = nsaVar.m1;
                String currentLang = nsaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                nsaVar.a0.f();
                return;
            case 7:
                hpa hpaVar = nsaVar.a0;
                if (hpaVar.d()) {
                    hpaVar.h();
                    return;
                } else {
                    hpaVar.f();
                    return;
                }
            case 8:
                hpa hpaVar2 = nsaVar.a0;
                hpaVar2.b(hpaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = nsaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                return;
            case 10:
                e eVar3 = nsaVar.y1;
                try {
                    my6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = my6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = nsaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new u0a(nsaVar, f, (byte) 7));
                return;
            case 12:
                ipa ipaVar = nsaVar.b0;
                ipaVar.getClass();
                ipaVar.i(new l29(ipaVar, (byte) 1), null);
                return;
            case 13:
                nsaVar.b0.setReordering(true);
                return;
            case 14:
                if (!nsaVar.q0()) {
                    nsaVar.H1();
                    return;
                }
                return;
            default:
                nsaVar.p1(false);
                yua yuaVar = nsaVar.I;
                if (yuaVar != null) {
                    yuaVar.x(true);
                } else {
                    nsaVar.H.r(true);
                }
                nsaVar.d1 = 0;
                return;
        }
    }
}
