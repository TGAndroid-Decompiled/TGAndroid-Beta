package defpackage;

import android.content.Context;
import android.view.View;
public final class jp2 extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(lf7 lf7Var, dh3 dh3Var) {
        long j;
        s8d s8dVar = lf7Var.c;
        if (s8dVar != null) {
            aff M = aff.M(jp2.class);
            long j2 = s8dVar.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = s8dVar;
            M.I = dh3Var;
            return M;
        }
        iqb iqbVar = lf7Var.b;
        aff M2 = aff.M(jp2.class);
        if (iqbVar != null) {
            j = -iqbVar.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = iqbVar;
        M2.I = dh3Var;
        return M2;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        hh3 hh3Var = (hh3) view;
        hh3Var.setDialogCellDelegate((dh3) affVar.I);
        Object obj = affVar.H;
        boolean z2 = true;
        if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            hh3Var.T0 = gd2.e0(zhf.w0, iqbVar);
            qub U0 = gg7.w1(zhf.w0).U0(-iqbVar.id);
            if (U0 != null) {
                z2 = false;
            }
            hh3Var.S0 = z2;
            if (U0 != null) {
                hh3Var.setCustomMessageWithoutRebuild(null);
                hh3Var.c0(U0, 0, 0);
                return;
            }
            hh3Var.setCustomMessageWithoutRebuild(rf6.G(iqbVar.participants_count, "Members", new Object[0]));
            hh3Var.b0(-iqbVar.id, null, 0, false, false);
        } else if (obj instanceof s8d) {
            s8d s8dVar = (s8d) obj;
            hh3Var.T0 = gd2.f0(zhf.w0, s8dVar);
            qub U02 = gg7.w1(zhf.w0).U0(s8dVar.id);
            if (U02 != null) {
                z2 = false;
            }
            hh3Var.S0 = z2;
            if (U02 != null) {
                hh3Var.setCustomMessageWithoutRebuild(null);
                hh3Var.c0(U02, 0, 0);
                return;
            }
            hh3Var.setCustomMessageWithoutRebuild(rf6.M0(2131753111, null));
            hh3Var.b0(s8dVar.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        hh3 hh3Var = new hh3(null, context, false, i, wueVar);
        hh3Var.R0 = true;
        return hh3Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }
}
