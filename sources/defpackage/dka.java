package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dka implements Runnable {
    public final byte a;
    public final eoa b;

    public dka(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                eoaVar.p2 = (int) eoaVar.S0.c(eoa.v2);
                eoaVar.n();
                if (eoaVar.b0 != null) {
                    eoaVar.F1();
                }
                zma[] zmaVarArr = eoaVar.n0;
                if (zmaVarArr != null) {
                    for (zma zmaVar : zmaVarArr) {
                        if (zmaVar != null) {
                            int paddingTop = zmaVar.h.getPaddingTop();
                            jla jlaVar = zmaVar.h;
                            int paddingLeft = jlaVar.getPaddingLeft();
                            int T = eoaVar.T(zmaVar.F);
                            int paddingRight = zmaVar.h.getPaddingRight();
                            jla jlaVar2 = zmaVar.h;
                            int S = eoaVar.S(eoaVar.s0());
                            jlaVar2.i3 = S;
                            jlaVar.setPadding(paddingLeft, T, paddingRight, S);
                            gl.K(zmaVar.h, new gka(zmaVar, paddingTop - zmaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                ij.P(eoaVar.getContext(), eoaVar.y1, eoaVar.I1, new eka(eoaVar));
                return;
            case 2:
                Bundle j = sw6.j(2, "type");
                j.putLong("dialog_id", -eoaVar.g1.id);
                kp6 kp6Var = new kp6(j, null);
                kp6Var.c = eoaVar.g1;
                eoaVar.y1.presentFragment(kp6Var);
                return;
            case 3:
                e eVar = eoaVar.y1;
                ugb D = ugb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = eoaVar.m1;
                String currentLang = eoaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                eoaVar.a0.f();
                return;
            case 5:
                ala alaVar = eoaVar.a0;
                if (alaVar.d()) {
                    alaVar.h();
                    return;
                } else {
                    alaVar.f();
                    return;
                }
            case 6:
                ala alaVar2 = eoaVar.a0;
                alaVar2.b(alaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = eoaVar.y1;
                eVar2.getMessagesController().b5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new ov1(bundle), true);
                return;
            case 8:
                e eVar3 = eoaVar.y1;
                try {
                    ov6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = ov6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = eoaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ij.r(eVar4, false, null, f, false, true, false, true, new t1a(eoaVar, f, (byte) 5));
                return;
            case 10:
                bla blaVar = eoaVar.b0;
                blaVar.getClass();
                blaVar.h(new by8(blaVar, (byte) 1), null);
                return;
            case 11:
                eoaVar.b0.setReordering(true);
                return;
            case 12:
                if (!eoaVar.n0()) {
                    eoaVar.C1();
                    return;
                }
                return;
            case 13:
                eoaVar.l1(false);
                kqa kqaVar = eoaVar.I;
                if (kqaVar != null) {
                    kqaVar.x(true);
                } else {
                    eoaVar.H.r(true);
                }
                eoaVar.d1 = 0;
                return;
            default:
                eoaVar.g0();
                return;
        }
    }
}
