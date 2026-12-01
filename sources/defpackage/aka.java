package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aka implements Runnable {
    public final byte a;
    public final coa b;

    public aka(coa coaVar, byte b) {
        this.a = b;
        this.b = coaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        coa coaVar = this.b;
        switch (b) {
            case 0:
                coaVar.p2 = (int) coaVar.S0.c(coa.v2);
                coaVar.n();
                if (coaVar.b0 != null) {
                    coaVar.F1();
                }
                wma[] wmaVarArr = coaVar.n0;
                if (wmaVarArr != null) {
                    for (wma wmaVar : wmaVarArr) {
                        if (wmaVar != null) {
                            int paddingTop = wmaVar.h.getPaddingTop();
                            gla glaVar = wmaVar.h;
                            int paddingLeft = glaVar.getPaddingLeft();
                            int T = coaVar.T(wmaVar.F);
                            int paddingRight = wmaVar.h.getPaddingRight();
                            gla glaVar2 = wmaVar.h;
                            int S = coaVar.S(coaVar.s0());
                            glaVar2.i3 = S;
                            glaVar.setPadding(paddingLeft, T, paddingRight, S);
                            gl.K(wmaVar.h, new dka(wmaVar, paddingTop - wmaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                ij.P(coaVar.getContext(), coaVar.y1, coaVar.I1, new bka(coaVar));
                return;
            case 2:
                Bundle j = rw6.j(2, "type");
                j.putLong("dialog_id", -coaVar.g1.id);
                jp6 jp6Var = new jp6(j, null);
                jp6Var.c = coaVar.g1;
                coaVar.y1.presentFragment(jp6Var);
                return;
            case 3:
                e eVar = coaVar.y1;
                rgb D = rgb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = coaVar.m1;
                String currentLang = coaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                coaVar.a0.f();
                return;
            case 5:
                xka xkaVar = coaVar.a0;
                if (xkaVar.d()) {
                    xkaVar.h();
                    return;
                } else {
                    xkaVar.f();
                    return;
                }
            case 6:
                xka xkaVar2 = coaVar.a0;
                xkaVar2.b(xkaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = coaVar.y1;
                eVar2.getMessagesController().b5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new ov1(bundle), true);
                return;
            case 8:
                e eVar3 = coaVar.y1;
                try {
                    nv6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = nv6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = coaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ij.r(eVar4, false, null, f, false, true, false, true, new q1a(coaVar, f, (byte) 5));
                return;
            case 10:
                yka ykaVar = coaVar.b0;
                ykaVar.getClass();
                ykaVar.h(new yx8(ykaVar, (byte) 1), null);
                return;
            case 11:
                coaVar.b0.setReordering(true);
                return;
            case 12:
                if (!coaVar.n0()) {
                    coaVar.C1();
                    return;
                }
                return;
            case 13:
                coaVar.l1(false);
                hqa hqaVar = coaVar.I;
                if (hqaVar != null) {
                    hqaVar.x(true);
                } else {
                    coaVar.H.r(true);
                }
                coaVar.d1 = 0;
                return;
            default:
                coaVar.g0();
                return;
        }
    }
}
