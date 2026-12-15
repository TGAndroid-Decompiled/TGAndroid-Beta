package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class cbc implements qb4, anc, bnc {
    public final vbc a;

    public cbc(vbc vbcVar) {
        this.a = vbcVar;
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        vbc vbcVar = this.a;
        boolean z = false;
        if (!vbcVar.K.l3 && !vbcVar.y.l3) {
            Object obj = kicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = vbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        vbc vbcVar = this.a;
        if (vbcVar.n) {
            vmc vmcVar = vbcVar.j0;
            if (vmcVar != null) {
                vmcVar.a(Long.valueOf(kicVar.C), Boolean.FALSE);
            }
        } else if (kicVar.C == -2) {
            Runnable runnable = vbcVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            vmc vmcVar2 = vbcVar.h0;
            if (vmcVar2 != null) {
                vmcVar2.a(Integer.valueOf(kicVar.d), Boolean.FALSE);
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
