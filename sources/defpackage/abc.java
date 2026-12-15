package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class abc implements qb4, xmc, ymc {
    public final tbc a;

    public abc(tbc tbcVar) {
        this.a = tbcVar;
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        tbc tbcVar = this.a;
        boolean z = false;
        if (!tbcVar.K.l3 && !tbcVar.y.l3) {
            Object obj = iicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = tbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        tbc tbcVar = this.a;
        if (tbcVar.n) {
            smc smcVar = tbcVar.j0;
            if (smcVar != null) {
                smcVar.a(Long.valueOf(iicVar.C), Boolean.FALSE);
            }
        } else if (iicVar.C == -2) {
            Runnable runnable = tbcVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            smc smcVar2 = tbcVar.h0;
            if (smcVar2 != null) {
                smcVar2.a(Integer.valueOf(iicVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.e();
    }

    @Override
    public final void E(float f, int i) {
    }
}
