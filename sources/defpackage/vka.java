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
                uoaVar.r2 = (int) uoaVar.S0.c(uoa.x2);
                uoaVar.p();
                if (uoaVar.b0 != null) {
                    uoaVar.K1();
                }
                pna[] pnaVarArr = uoaVar.n0;
                if (pnaVarArr != null) {
                    for (pna pnaVar : pnaVarArr) {
                        if (pnaVar != null) {
                            int paddingTop = pnaVar.h.getPaddingTop();
                            zla zlaVar = pnaVar.h;
                            int paddingLeft = zlaVar.getPaddingLeft();
                            int V = uoaVar.V(pnaVar.F);
                            int paddingRight = pnaVar.h.getPaddingRight();
                            zla zlaVar2 = pnaVar.h;
                            int U = uoaVar.U(uoaVar.w0());
                            zlaVar2.i3 = U;
                            zlaVar.setPadding(paddingLeft, V, paddingRight, U);
                            pl.K(pnaVar.h, new yka(pnaVar, paddingTop - pnaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                rj.P(uoaVar.getContext(), uoaVar.y1, uoaVar.I1, new wka(uoaVar));
                return;
            case 2:
                Bundle j = x07.j(2, "type");
                j.putLong("dialog_id", -uoaVar.g1.id);
                eq6 eq6Var = new eq6(j, null);
                eq6Var.c = uoaVar.g1;
                uoaVar.y1.presentFragment(eq6Var);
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
                rla rlaVar = uoaVar.a0;
                if (rlaVar.d()) {
                    rlaVar.h();
                    return;
                } else {
                    rlaVar.f();
                    return;
                }
            case 6:
                rla rlaVar2 = uoaVar.a0;
                rlaVar2.b(rlaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = uoaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new cw1(bundle), true);
                return;
            case 8:
                e eVar3 = uoaVar.y1;
                try {
                    iw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = iw6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = uoaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                rj.r(eVar4, false, null, f, false, true, false, true, new k2a(uoaVar, f, (byte) 5));
                return;
            case 10:
                sla slaVar = uoaVar.b0;
                slaVar.getClass();
                slaVar.i(new uy8(slaVar, (byte) 1), null);
                return;
            case 11:
                uoaVar.b0.setReordering(true);
                return;
            case 12:
                if (!uoaVar.q0()) {
                    uoaVar.H1();
                    return;
                }
                return;
            case 13:
                uoaVar.p1(false);
                bra braVar = uoaVar.I;
                if (braVar != null) {
                    braVar.w(true);
                } else {
                    uoaVar.H.r(true);
                }
                uoaVar.d1 = 0;
                return;
            default:
                uoaVar.j0();
                return;
        }
    }
}
