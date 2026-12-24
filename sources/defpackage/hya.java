package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hya implements Runnable {
    public final byte a;
    public final a2b b;

    public hya(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override
    public final void run() {
        kza kzaVar;
        byte b = this.a;
        int i = 0;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                a2bVar.e2 = (int) a2bVar.G0.c(a2b.l2);
                a2bVar.n();
                if (a2bVar.O != null) {
                    a2bVar.J1();
                }
                w0b[] w0bVarArr = a2bVar.b0;
                if (w0bVarArr != null) {
                    for (w0b w0bVar : w0bVarArr) {
                        if (w0bVar != null) {
                            int paddingTop = w0bVar.h.getPaddingTop();
                            kza kzaVar2 = w0bVar.h;
                            int paddingLeft = kzaVar2.getPaddingLeft();
                            int U = a2bVar.U(w0bVar.y);
                            int paddingRight = w0bVar.h.getPaddingRight();
                            kza kzaVar3 = w0bVar.h;
                            int T = a2bVar.T(a2bVar.y0());
                            kzaVar3.l3 = T;
                            kzaVar2.setPadding(paddingLeft, U, paddingRight, T);
                            cn.K(w0bVar.h, new kya(w0bVar, paddingTop - w0bVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                a2bVar.setVisibleHeight(a2bVar.D1);
                return;
            case 2:
                el.P(a2bVar.getContext(), a2bVar.k1, a2bVar.u1, new iya(a2bVar));
                return;
            case 3:
                Bundle i2 = dg9.i(2, "type");
                i2.putLong("dialog_id", -a2bVar.W0.id);
                f07 f07Var = new f07(i2, null);
                f07Var.c = a2bVar.W0;
                a2bVar.k1.presentFragment(f07Var);
                return;
            case 4:
                e eVar = a2bVar.k1;
                svb D = svb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = a2bVar.c1;
                String currentLang = a2bVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                a2bVar.N.f();
                return;
            case 6:
                cza czaVar = a2bVar.N;
                if (czaVar.d()) {
                    czaVar.h();
                    return;
                } else {
                    czaVar.f();
                    return;
                }
            case 7:
                cza czaVar2 = a2bVar.N;
                czaVar2.b(czaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = a2bVar.k1;
                eVar2.getMessagesController().g5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new yx1(bundle), true);
                return;
            case 9:
                e eVar3 = a2bVar.k1;
                try {
                    x57 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = x57.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = a2bVar.k1;
                TLRPC.User f = eVar4.getUserConfig().f();
                el.r(eVar4, false, null, f, false, true, false, true, new l9a(a2bVar, f, (byte) 8));
                return;
            case 11:
                dza dzaVar = a2bVar.O;
                dzaVar.getClass();
                dzaVar.i(new xa9(dzaVar, (byte) 1), null);
                return;
            case 12:
                a2bVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                a2bVar.r1(false);
                v4b v4bVar = a2bVar.f;
                if (v4bVar != null) {
                    v4bVar.y(true);
                } else {
                    a2bVar.e.s(true);
                }
                a2bVar.T0 = 0;
                return;
            default:
                a2bVar.j0();
                return;
        }
        while (true) {
            w0b[] w0bVarArr2 = a2bVar.b0;
            if (i < w0bVarArr2.length) {
                w0b w0bVar2 = w0bVarArr2[i];
                if (w0bVar2 == null || (kzaVar = w0bVar2.h) == null || !kzaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                a2bVar.G1();
                return;
            }
        }
    }
}
