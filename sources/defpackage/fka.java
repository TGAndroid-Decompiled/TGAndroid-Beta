package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fka implements Runnable {
    public final byte a;
    public final foa b;

    public fka(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.p2 = (int) foaVar.S0.c(foa.v2);
                foaVar.n();
                if (foaVar.b0 != null) {
                    foaVar.F1();
                }
                zma[] zmaVarArr = foaVar.n0;
                if (zmaVarArr != null) {
                    for (zma zmaVar : zmaVarArr) {
                        if (zmaVar != null) {
                            int paddingTop = zmaVar.h.getPaddingTop();
                            jla jlaVar = zmaVar.h;
                            int paddingLeft = jlaVar.getPaddingLeft();
                            int T = foaVar.T(zmaVar.F);
                            int paddingRight = zmaVar.h.getPaddingRight();
                            jla jlaVar2 = zmaVar.h;
                            int S = foaVar.S(foaVar.s0());
                            jlaVar2.i3 = S;
                            jlaVar.setPadding(paddingLeft, T, paddingRight, S);
                            gl.K(zmaVar.h, new ika(zmaVar, paddingTop - zmaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                ij.P(foaVar.getContext(), foaVar.y1, foaVar.I1, new gka(foaVar));
                return;
            case 2:
                Bundle j = rw6.j(2, "type");
                j.putLong("dialog_id", -foaVar.g1.id);
                jp6 jp6Var = new jp6(j, null);
                jp6Var.c = foaVar.g1;
                foaVar.y1.presentFragment(jp6Var);
                return;
            case 3:
                e eVar = foaVar.y1;
                vgb D = vgb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = foaVar.m1;
                String currentLang = foaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                foaVar.a0.f();
                return;
            case 5:
                bla blaVar = foaVar.a0;
                if (blaVar.d()) {
                    blaVar.h();
                    return;
                } else {
                    blaVar.f();
                    return;
                }
            case 6:
                bla blaVar2 = foaVar.a0;
                blaVar2.b(blaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = foaVar.y1;
                eVar2.getMessagesController().b5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new ov1(bundle), true);
                return;
            case 8:
                e eVar3 = foaVar.y1;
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
                e eVar4 = foaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ij.r(eVar4, false, null, f, false, true, false, true, new u1a(foaVar, f, (byte) 5));
                return;
            case 10:
                cla claVar = foaVar.b0;
                claVar.getClass();
                claVar.h(new cy8(claVar, (byte) 1), null);
                return;
            case 11:
                foaVar.b0.setReordering(true);
                return;
            case 12:
                if (!foaVar.n0()) {
                    foaVar.C1();
                    return;
                }
                return;
            case 13:
                foaVar.l1(false);
                lqa lqaVar = foaVar.I;
                if (lqaVar != null) {
                    lqaVar.x(true);
                } else {
                    foaVar.H.r(true);
                }
                foaVar.d1 = 0;
                return;
            default:
                foaVar.g0();
                return;
        }
    }
}
