package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vka implements Runnable {
    public final byte a;
    public final uoa b;

    public vka(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                uoaVar.p2 = (int) uoaVar.S0.c(uoa.v2);
                uoaVar.n();
                if (uoaVar.b0 != null) {
                    uoaVar.F1();
                }
                ona[] onaVarArr = uoaVar.n0;
                if (onaVarArr != null) {
                    for (ona onaVar : onaVarArr) {
                        if (onaVar != null) {
                            int paddingTop = onaVar.h.getPaddingTop();
                            yla ylaVar = onaVar.h;
                            int paddingLeft = ylaVar.getPaddingLeft();
                            int T = uoaVar.T(onaVar.F);
                            int paddingRight = onaVar.h.getPaddingRight();
                            yla ylaVar2 = onaVar.h;
                            int S = uoaVar.S(uoaVar.s0());
                            ylaVar2.i3 = S;
                            ylaVar.setPadding(paddingLeft, T, paddingRight, S);
                            ol.K(onaVar.h, new yka(onaVar, paddingTop - onaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                qj.P(uoaVar.getContext(), uoaVar.y1, uoaVar.I1, new wka(uoaVar));
                return;
            case 2:
                Bundle j = ny6.j(2, "type");
                j.putLong("dialog_id", -uoaVar.g1.id);
                dq6 dq6Var = new dq6(j, null);
                dq6Var.c = uoaVar.g1;
                uoaVar.y1.presentFragment(dq6Var);
                return;
            case 3:
                e eVar = uoaVar.y1;
                ohb D = ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = uoaVar.m1;
                String currentLang = uoaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                uoaVar.a0.f();
                return;
            case 5:
                qla qlaVar = uoaVar.a0;
                if (qlaVar.d()) {
                    qlaVar.h();
                    return;
                } else {
                    qlaVar.f();
                    return;
                }
            case 6:
                qla qlaVar2 = uoaVar.a0;
                qlaVar2.b(qlaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = uoaVar.y1;
                eVar2.getMessagesController().a5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new bw1(bundle), true);
                return;
            case 8:
                e eVar3 = uoaVar.y1;
                try {
                    hw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = hw6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = uoaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                qj.r(eVar4, false, null, f, false, true, false, true, new k2a(uoaVar, f, (byte) 5));
                return;
            case 10:
                rla rlaVar = uoaVar.b0;
                rlaVar.getClass();
                rlaVar.h(new ty8(rlaVar, (byte) 1), null);
                return;
            case 11:
                uoaVar.b0.setReordering(true);
                return;
            case 12:
                if (!uoaVar.n0()) {
                    uoaVar.C1();
                    return;
                }
                return;
            case 13:
                uoaVar.l1(false);
                bra braVar = uoaVar.I;
                if (braVar != null) {
                    braVar.w(true);
                } else {
                    uoaVar.H.r(true);
                }
                uoaVar.d1 = 0;
                return;
            default:
                uoaVar.g0();
                return;
        }
    }
}
