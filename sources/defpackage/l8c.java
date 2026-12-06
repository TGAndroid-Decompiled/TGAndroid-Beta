package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class l8c implements wa4, kkc, lkc {
    public final d9c a;

    public l8c(d9c d9cVar) {
        this.a = d9cVar;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        d9c d9cVar = this.a;
        boolean z = false;
        if (!d9cVar.K.l3 && !d9cVar.y.l3) {
            Object obj = yfcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = d9cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        d9c d9cVar = this.a;
        if (d9cVar.n) {
            fkc fkcVar = d9cVar.j0;
            if (fkcVar != null) {
                fkcVar.a(Long.valueOf(yfcVar.C), Boolean.FALSE);
            }
        } else if (yfcVar.C == -2) {
            Runnable runnable = d9cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            fkc fkcVar2 = d9cVar.h0;
            if (fkcVar2 != null) {
                fkcVar2.a(Integer.valueOf(yfcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.e();
    }

    @Override
    public final void J(float f, int i) {
    }
}
