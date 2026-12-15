package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class rac implements nb4, omc, pmc {
    public final kbc a;

    public rac(kbc kbcVar) {
        this.a = kbcVar;
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        kbc kbcVar = this.a;
        boolean z = false;
        if (!kbcVar.K.l3 && !kbcVar.y.l3) {
            Object obj = zhcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = kbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kbc kbcVar = this.a;
        if (kbcVar.n) {
            jmc jmcVar = kbcVar.j0;
            if (jmcVar != null) {
                jmcVar.a(Long.valueOf(zhcVar.C), Boolean.FALSE);
            }
        } else if (zhcVar.C == -2) {
            Runnable runnable = kbcVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            jmc jmcVar2 = kbcVar.h0;
            if (jmcVar2 != null) {
                jmcVar2.a(Integer.valueOf(zhcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.e();
    }

    @Override
    public final void F(float f, int i) {
    }
}
