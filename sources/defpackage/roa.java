package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class roa implements Runnable {
    public final byte a;
    public final tsa b;

    public roa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                tsaVar.j0();
                return;
            case 1:
                tsaVar.u2 = (int) tsaVar.S0.c(tsa.A2);
                tsaVar.p();
                if (tsaVar.b0 != null) {
                    tsaVar.K1();
                }
                nra[] nraVarArr = tsaVar.n0;
                if (nraVarArr != null) {
                    for (nra nraVar : nraVarArr) {
                        if (nraVar != null) {
                            int paddingTop = nraVar.h.getPaddingTop();
                            wpa wpaVar = nraVar.h;
                            int paddingLeft = wpaVar.getPaddingLeft();
                            int V = tsaVar.V(nraVar.F);
                            int paddingRight = nraVar.h.getPaddingRight();
                            wpa wpaVar2 = nraVar.h;
                            int U = tsaVar.U(tsaVar.w0());
                            wpaVar2.j3 = U;
                            wpaVar.setPadding(paddingLeft, V, paddingRight, U);
                            bm.K(nraVar.h, new voa(nraVar, paddingTop - nraVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                tsaVar.setVisibleHeight(tsaVar.S1);
                return;
            case 3:
                dk.P(tsaVar.getContext(), tsaVar.y1, tsaVar.I1, new toa(tsaVar));
                return;
            case 4:
                Bundle j = g37.j(2, "type");
                j.putLong("dialog_id", -tsaVar.g1.id);
                zs6 zs6Var = new zs6(j, null);
                zs6Var.c = tsaVar.g1;
                tsaVar.y1.presentFragment(zs6Var);
                return;
            case 5:
                e eVar = tsaVar.y1;
                zlb D = zlb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = tsaVar.m1;
                String currentLang = tsaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 6:
                tsaVar.a0.f();
                return;
            case 7:
                npa npaVar = tsaVar.a0;
                if (npaVar.d()) {
                    npaVar.h();
                    return;
                } else {
                    npaVar.f();
                    return;
                }
            case 8:
                npa npaVar2 = tsaVar.a0;
                npaVar2.b(npaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = tsaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                return;
            case 10:
                e eVar3 = tsaVar.y1;
                try {
                    sy6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = sy6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = tsaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new a1a(tsaVar, f, (byte) 7));
                return;
            case 12:
                opa opaVar = tsaVar.b0;
                opaVar.getClass();
                opaVar.i(new r29(opaVar, (byte) 1), null);
                return;
            case 13:
                tsaVar.b0.setReordering(true);
                return;
            case 14:
                if (!tsaVar.q0()) {
                    tsaVar.H1();
                    return;
                }
                return;
            default:
                tsaVar.p1(false);
                eva evaVar = tsaVar.I;
                if (evaVar != null) {
                    evaVar.x(true);
                } else {
                    tsaVar.H.r(true);
                }
                tsaVar.d1 = 0;
                return;
        }
    }
}
