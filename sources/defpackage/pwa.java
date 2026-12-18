package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pwa implements Runnable {
    public final byte a;
    public final m0b b;

    public pwa(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void run() {
        txa txaVar;
        byte b = this.a;
        int i = 0;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.i0();
                return;
            case 1:
                m0bVar.d2 = (int) m0bVar.G0.c(m0b.k2);
                m0bVar.n();
                if (m0bVar.O != null) {
                    m0bVar.I1();
                }
                hza[] hzaVarArr = m0bVar.b0;
                if (hzaVarArr != null) {
                    for (hza hzaVar : hzaVarArr) {
                        if (hzaVar != null) {
                            int paddingTop = hzaVar.h.getPaddingTop();
                            txa txaVar2 = hzaVar.h;
                            int paddingLeft = txaVar2.getPaddingLeft();
                            int T = m0bVar.T(hzaVar.y);
                            int paddingRight = hzaVar.h.getPaddingRight();
                            txa txaVar3 = hzaVar.h;
                            int S = m0bVar.S(m0bVar.x0());
                            txaVar3.m3 = S;
                            txaVar2.setPadding(paddingLeft, T, paddingRight, S);
                            cm.K(hzaVar.h, new twa(hzaVar, paddingTop - hzaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 2:
                m0bVar.setVisibleHeight(m0bVar.B1);
                return;
            case 3:
                ek.P(m0bVar.getContext(), m0bVar.i1, m0bVar.s1, new rwa(m0bVar));
                return;
            case 4:
                Bundle j = le9.j(2, "type");
                j.putLong("dialog_id", -m0bVar.U0.id);
                uy6 uy6Var = new uy6(j, null);
                uy6Var.c = m0bVar.U0;
                m0bVar.i1.presentFragment(uy6Var);
                return;
            case 5:
                e eVar = m0bVar.i1;
                qtb D = qtb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = m0bVar.a1;
                String currentLang = m0bVar.N.getCurrentLang();
                D.z0 = j2;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j2;
                D.A0 = currentLang;
                return;
            case 6:
                m0bVar.N.f();
                return;
            case 7:
                lxa lxaVar = m0bVar.N;
                if (lxaVar.d()) {
                    lxaVar.h();
                    return;
                } else {
                    lxaVar.f();
                    return;
                }
            case 8:
                lxa lxaVar2 = m0bVar.N;
                lxaVar2.b(lxaVar2.getCurrentLang());
                return;
            case 9:
                e eVar2 = m0bVar.i1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new zw1(bundle), true);
                return;
            case 10:
                e eVar3 = m0bVar.i1;
                try {
                    l47 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = l47.X1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = m0bVar.i1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ek.r(eVar4, false, null, f, false, true, false, true, new g8a(m0bVar, f, (byte) 8));
                return;
            case 12:
                mxa mxaVar = m0bVar.O;
                mxaVar.getClass();
                mxaVar.i(new j99(mxaVar, (byte) 1), null);
                return;
            case 13:
                m0bVar.O.setReordering(true);
                return;
            case 14:
                break;
            default:
                m0bVar.q1(false);
                z2b z2bVar = m0bVar.f;
                if (z2bVar != null) {
                    z2bVar.w(true);
                } else {
                    m0bVar.e.r(true);
                }
                m0bVar.R0 = 0;
                return;
        }
        while (true) {
            hza[] hzaVarArr2 = m0bVar.b0;
            if (i < hzaVarArr2.length) {
                hza hzaVar2 = hzaVarArr2[i];
                if (hzaVar2 == null || (txaVar = hzaVar2.h) == null || !txaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                m0bVar.F1();
                return;
            }
        }
    }
}
