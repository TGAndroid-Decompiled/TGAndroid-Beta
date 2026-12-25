package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gxa implements Runnable {
    public final byte a;
    public final a1b b;

    public gxa(a1b a1bVar, byte b) {
        this.a = b;
        this.b = a1bVar;
    }

    @Override
    public final void run() {
        kya kyaVar;
        byte b = this.a;
        int i = 0;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                a1bVar.e2 = (int) a1bVar.G0.c(a1b.l2);
                a1bVar.n();
                if (a1bVar.O != null) {
                    a1bVar.J1();
                }
                wza[] wzaVarArr = a1bVar.b0;
                if (wzaVarArr != null) {
                    for (wza wzaVar : wzaVarArr) {
                        if (wzaVar != null) {
                            int paddingTop = wzaVar.h.getPaddingTop();
                            kya kyaVar2 = wzaVar.h;
                            int paddingLeft = kyaVar2.getPaddingLeft();
                            int U = a1bVar.U(wzaVar.y);
                            int paddingRight = wzaVar.h.getPaddingRight();
                            kya kyaVar3 = wzaVar.h;
                            int T = a1bVar.T(a1bVar.y0());
                            kyaVar3.l3 = T;
                            kyaVar2.setPadding(paddingLeft, U, paddingRight, T);
                            cn.K(wzaVar.h, new jxa(wzaVar, paddingTop - wzaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1bVar.setVisibleHeight(a1bVar.D1);
                return;
            case 2:
                el.P(a1bVar.getContext(), a1bVar.k1, a1bVar.u1, new hxa(a1bVar));
                return;
            case 3:
                Bundle i2 = hd9.i(2, "type");
                i2.putLong("dialog_id", -a1bVar.W0.id);
                qz6 qz6Var = new qz6(i2, null);
                qz6Var.c = a1bVar.W0;
                a1bVar.k1.presentFragment(qz6Var);
                return;
            case 4:
                e eVar = a1bVar.k1;
                uub D = uub.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = a1bVar.c1;
                String currentLang = a1bVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                a1bVar.N.f();
                return;
            case 6:
                cya cyaVar = a1bVar.N;
                if (cyaVar.d()) {
                    cyaVar.h();
                    return;
                } else {
                    cyaVar.f();
                    return;
                }
            case 7:
                cya cyaVar2 = a1bVar.N;
                cyaVar2.b(cyaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = a1bVar.k1;
                eVar2.getMessagesController().h5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new wx1(bundle), true);
                return;
            case 9:
                e eVar3 = a1bVar.k1;
                try {
                    i57 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = i57.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = a1bVar.k1;
                TLRPC.User f = eVar4.getUserConfig().f();
                el.r(eVar4, false, null, f, false, true, false, true, new l8a(a1bVar, f, (byte) 8));
                return;
            case 11:
                dya dyaVar = a1bVar.O;
                dyaVar.getClass();
                dyaVar.i(new y99(dyaVar, (byte) 1), null);
                return;
            case 12:
                a1bVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                a1bVar.r1(false);
                v3b v3bVar = a1bVar.f;
                if (v3bVar != null) {
                    v3bVar.z(true);
                } else {
                    a1bVar.e.t(true);
                }
                a1bVar.T0 = 0;
                return;
            default:
                a1bVar.j0();
                return;
        }
        while (true) {
            wza[] wzaVarArr2 = a1bVar.b0;
            if (i < wzaVarArr2.length) {
                wza wzaVar2 = wzaVarArr2[i];
                if (wzaVar2 == null || (kyaVar = wzaVar2.h) == null || !kyaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                a1bVar.G1();
                return;
            }
        }
    }
}
