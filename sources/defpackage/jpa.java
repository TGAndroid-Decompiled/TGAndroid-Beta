package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;
public final class jpa implements Runnable {
    public final byte a;
    public final nsa b;

    public jpa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void run() {
        kqa kqaVar;
        byte b = this.a;
        int i = 0;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.e2 = (int) nsaVar.G0.c(nsa.l2);
                nsaVar.n();
                if (nsaVar.O != null) {
                    nsaVar.K1();
                }
                lra[] lraVarArr = nsaVar.b0;
                if (lraVarArr != null) {
                    int length = lraVarArr.length;
                    while (i < length) {
                        lra lraVar = lraVarArr[i];
                        if (lraVar != null) {
                            int paddingTop = lraVar.h.getPaddingTop();
                            kqa kqaVar2 = lraVar.h;
                            int paddingLeft = kqaVar2.getPaddingLeft();
                            int V = nsaVar.V(lraVar.y);
                            int paddingRight = lraVar.h.getPaddingRight();
                            kqa kqaVar3 = lraVar.h;
                            int U = nsaVar.U(nsaVar.z0());
                            kqaVar3.l3 = U;
                            kqaVar2.setPadding(paddingLeft, V, paddingRight, U);
                            nm.K(lraVar.h, new lpa(lraVar, paddingTop - lraVar.h.getPaddingTop(), (byte) 1));
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                nsaVar.setVisibleHeight(nsaVar.D1);
                return;
            case 2:
                qk.P(nsaVar.getContext(), nsaVar.k1, nsaVar.u1, new kpa(nsaVar));
                return;
            case 3:
                Bundle i2 = y69.i(2, "type");
                i2.putLong("dialog_id", -nsaVar.W0.id);
                gu6 gu6Var = new gu6(i2, null);
                gu6Var.c = nsaVar.W0;
                nsaVar.k1.presentFragment(gu6Var);
                return;
            case 4:
                e eVar = nsaVar.k1;
                rlb D = rlb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = nsaVar.c1;
                String currentLang = nsaVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                nsaVar.N.f();
                return;
            case 6:
                dqa dqaVar = nsaVar.N;
                if (dqaVar.d()) {
                    dqaVar.h();
                    return;
                } else {
                    dqaVar.f();
                    return;
                }
            case 7:
                dqa dqaVar2 = nsaVar.N;
                dqaVar2.b(dqaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = nsaVar.k1;
                eVar2.getMessagesController().g5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new yv1(bundle), true);
                return;
            case 9:
                e eVar3 = nsaVar.k1;
                try {
                    zz6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = zz6.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = nsaVar.k1;
                k2d f = eVar4.getUserConfig().f();
                qk.r(eVar4, false, null, f, false, true, false, true, new hv9(nsaVar, f, (byte) 10));
                return;
            case 11:
                eqa eqaVar = nsaVar.O;
                eqaVar.getClass();
                eqaVar.i(new r39(eqaVar, (byte) 1), null);
                return;
            case 12:
                nsaVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                nsaVar.s1(false);
                gva gvaVar = nsaVar.f;
                if (gvaVar != null) {
                    gvaVar.y(true);
                } else {
                    nsaVar.e.t(true);
                }
                nsaVar.T0 = 0;
                return;
            default:
                nsaVar.k0();
                return;
        }
        while (true) {
            lra[] lraVarArr2 = nsaVar.b0;
            if (i < lraVarArr2.length) {
                lra lraVar2 = lraVarArr2[i];
                if (lraVar2 == null || (kqaVar = lraVar2.h) == null || !kqaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                nsaVar.H1();
                return;
            }
        }
    }
}
