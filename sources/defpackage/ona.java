package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;
public final class ona implements Runnable {
    public final byte a;
    public final uqa b;

    public ona(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override
    public final void run() {
        roa roaVar;
        byte b = this.a;
        int i = 0;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.e2 = (int) uqaVar.G0.c(uqa.l2);
                uqaVar.n();
                if (uqaVar.O != null) {
                    uqaVar.K1();
                }
                spa[] spaVarArr = uqaVar.b0;
                if (spaVarArr != null) {
                    int length = spaVarArr.length;
                    while (i < length) {
                        spa spaVar = spaVarArr[i];
                        if (spaVar != null) {
                            int paddingTop = spaVar.h.getPaddingTop();
                            roa roaVar2 = spaVar.h;
                            int paddingLeft = roaVar2.getPaddingLeft();
                            int V = uqaVar.V(spaVar.y);
                            int paddingRight = spaVar.h.getPaddingRight();
                            roa roaVar3 = spaVar.h;
                            int U = uqaVar.U(uqaVar.z0());
                            roaVar3.l3 = U;
                            roaVar2.setPadding(paddingLeft, V, paddingRight, U);
                            nm.K(spaVar.h, new qna(spaVar, paddingTop - spaVar.h.getPaddingTop(), (byte) 1));
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                uqaVar.setVisibleHeight(uqaVar.D1);
                return;
            case 2:
                qk.P(uqaVar.getContext(), uqaVar.k1, uqaVar.u1, new pna(uqaVar));
                return;
            case 3:
                Bundle i2 = g59.i(2, "type");
                i2.putLong("dialog_id", -uqaVar.W0.id);
                zs6 zs6Var = new zs6(i2, null);
                zs6Var.c = uqaVar.W0;
                uqaVar.k1.presentFragment(zs6Var);
                return;
            case 4:
                e eVar = uqaVar.k1;
                xjb D = xjb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = uqaVar.c1;
                String currentLang = uqaVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                uqaVar.N.f();
                return;
            case 6:
                koa koaVar = uqaVar.N;
                if (koaVar.d()) {
                    koaVar.h();
                    return;
                } else {
                    koaVar.f();
                    return;
                }
            case 7:
                koa koaVar2 = uqaVar.N;
                koaVar2.b(koaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = uqaVar.k1;
                eVar2.getMessagesController().i5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new yv1(bundle), true);
                return;
            case 9:
                e eVar3 = uqaVar.k1;
                try {
                    sy6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = sy6.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = uqaVar.k1;
                qzc f = eVar4.getUserConfig().f();
                qk.r(eVar4, false, null, f, false, true, false, true, new dx9(uqaVar, f, (byte) 9));
                return;
            case 11:
                loa loaVar = uqaVar.O;
                loaVar.getClass();
                loaVar.i(new a29(loaVar, (byte) 1), null);
                return;
            case 12:
                uqaVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                uqaVar.s1(false);
                mta mtaVar = uqaVar.f;
                if (mtaVar != null) {
                    mtaVar.y(true);
                } else {
                    uqaVar.e.t(true);
                }
                uqaVar.T0 = 0;
                return;
            default:
                uqaVar.k0();
                return;
        }
        while (true) {
            spa[] spaVarArr2 = uqaVar.b0;
            if (i < spaVarArr2.length) {
                spa spaVar2 = spaVarArr2[i];
                if (spaVar2 == null || (roaVar = spaVar2.h) == null || !roaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                uqaVar.H1();
                return;
            }
        }
    }
}
