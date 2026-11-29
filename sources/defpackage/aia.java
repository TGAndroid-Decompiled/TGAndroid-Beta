package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aia implements Runnable {
    public final byte a;
    public final zla b;

    public aia(zla zlaVar, byte b) {
        this.a = b;
        this.b = zlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                zlaVar.p2 = (int) zlaVar.S0.c(zla.v2);
                zlaVar.n();
                if (zlaVar.b0 != null) {
                    zlaVar.F1();
                }
                uka[] ukaVarArr = zlaVar.n0;
                if (ukaVarArr != null) {
                    for (uka ukaVar : ukaVarArr) {
                        if (ukaVar != null) {
                            int paddingTop = ukaVar.h.getPaddingTop();
                            eja ejaVar = ukaVar.h;
                            int paddingLeft = ejaVar.getPaddingLeft();
                            int T = zlaVar.T(ukaVar.F);
                            int paddingRight = ukaVar.h.getPaddingRight();
                            eja ejaVar2 = ukaVar.h;
                            int S = zlaVar.S(zlaVar.s0());
                            ejaVar2.i3 = S;
                            ejaVar.setPadding(paddingLeft, T, paddingRight, S);
                            hm.J(ukaVar.h, new dia(ukaVar, paddingTop - ukaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                jk.P(zlaVar.getContext(), zlaVar.y1, zlaVar.I1, new bia(zlaVar));
                return;
            case 2:
                Bundle j = ow6.j(2, "type");
                j.putLong("dialog_id", -zlaVar.g1.id);
                co6 co6Var = new co6(j, null);
                co6Var.c = zlaVar.g1;
                zlaVar.y1.presentFragment(co6Var);
                return;
            case 3:
                e eVar = zlaVar.y1;
                seb D = seb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = zlaVar.m1;
                String currentLang = zlaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                zlaVar.a0.f();
                return;
            case 5:
                wia wiaVar = zlaVar.a0;
                if (wiaVar.d()) {
                    wiaVar.h();
                    return;
                } else {
                    wiaVar.f();
                    return;
                }
            case 6:
                wia wiaVar2 = zlaVar.a0;
                wiaVar2.b(wiaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = zlaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new zv1(bundle), true);
                return;
            case 8:
                e eVar3 = zlaVar.y1;
                try {
                    iu6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = iu6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = zlaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                jk.r(eVar4, false, null, f, false, true, false, true, new sz9(zlaVar, f, (byte) 5));
                return;
            case 10:
                xia xiaVar = zlaVar.b0;
                xiaVar.getClass();
                xiaVar.h(new yv8(xiaVar, (byte) 1), null);
                return;
            case 11:
                zlaVar.b0.setReordering(true);
                return;
            case 12:
                if (!zlaVar.n0()) {
                    zlaVar.C1();
                    return;
                }
                return;
            case 13:
                zlaVar.l1(false);
                eoa eoaVar = zlaVar.I;
                if (eoaVar != null) {
                    eoaVar.p(true);
                } else {
                    zlaVar.H.p(true);
                }
                zlaVar.d1 = 0;
                return;
            default:
                zlaVar.g0();
                return;
        }
    }
}
