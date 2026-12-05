package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cma implements Runnable {
    public final byte a;
    public final bqa b;

    public cma(bqa bqaVar, byte b) {
        this.a = b;
        this.b = bqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                bqaVar.r2 = (int) bqaVar.S0.c(bqa.x2);
                bqaVar.p();
                if (bqaVar.b0 != null) {
                    bqaVar.K1();
                }
                xoa[] xoaVarArr = bqaVar.n0;
                if (xoaVarArr != null) {
                    for (xoa xoaVar : xoaVarArr) {
                        if (xoaVar != null) {
                            int paddingTop = xoaVar.h.getPaddingTop();
                            hna hnaVar = xoaVar.h;
                            int paddingLeft = hnaVar.getPaddingLeft();
                            int V = bqaVar.V(xoaVar.F);
                            int paddingRight = xoaVar.h.getPaddingRight();
                            hna hnaVar2 = xoaVar.h;
                            int U = bqaVar.U(bqaVar.w0());
                            hnaVar2.i3 = U;
                            hnaVar.setPadding(paddingLeft, V, paddingRight, U);
                            pl.K(xoaVar.h, new fma(xoaVar, paddingTop - xoaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                rj.P(bqaVar.getContext(), bqaVar.y1, bqaVar.I1, new dma(bqaVar));
                return;
            case 2:
                Bundle j = wx6.j(2, "type");
                j.putLong("dialog_id", -bqaVar.g1.id);
                pq6 pq6Var = new pq6(j, null);
                pq6Var.c = bqaVar.g1;
                bqaVar.y1.presentFragment(pq6Var);
                return;
            case 3:
                e eVar = bqaVar.y1;
                bjb D = bjb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = bqaVar.m1;
                String currentLang = bqaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                bqaVar.a0.f();
                return;
            case 5:
                zma zmaVar = bqaVar.a0;
                if (zmaVar.d()) {
                    zmaVar.h();
                    return;
                } else {
                    zmaVar.f();
                    return;
                }
            case 6:
                zma zmaVar2 = bqaVar.a0;
                zmaVar2.b(zmaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = bqaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new bw1(bundle), true);
                return;
            case 8:
                e eVar3 = bqaVar.y1;
                try {
                    sw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = sw6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = bqaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                rj.r(eVar4, false, null, f, false, true, false, true, new q3a(bqaVar, f, (byte) 5));
                return;
            case 10:
                ana anaVar = bqaVar.b0;
                anaVar.getClass();
                anaVar.i(new b09(anaVar, (byte) 1), null);
                return;
            case 11:
                bqaVar.b0.setReordering(true);
                return;
            case 12:
                if (!bqaVar.q0()) {
                    bqaVar.H1();
                    return;
                }
                return;
            case 13:
                bqaVar.p1(false);
                nsa nsaVar = bqaVar.I;
                if (nsaVar != null) {
                    nsaVar.w(true);
                } else {
                    bqaVar.H.r(true);
                }
                bqaVar.d1 = 0;
                return;
            default:
                bqaVar.j0();
                return;
        }
    }
}
