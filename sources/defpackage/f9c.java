package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class f9c implements ab4, elc, flc {
    public final x9c a;

    public f9c(x9c x9cVar) {
        this.a = x9cVar;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        x9c x9cVar = this.a;
        if (x9cVar.n) {
            zkc zkcVar = x9cVar.j0;
            if (zkcVar != null) {
                zkcVar.a(Long.valueOf(sgcVar.C), Boolean.FALSE);
            }
        } else if (sgcVar.C == -2) {
            Runnable runnable = x9cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            zkc zkcVar2 = x9cVar.h0;
            if (zkcVar2 != null) {
                zkcVar2.a(Integer.valueOf(sgcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        x9c x9cVar = this.a;
        boolean z = false;
        if (!x9cVar.K.l3 && !x9cVar.y.l3) {
            Object obj = sgcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = x9cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.e();
    }

    @Override
    public final void D(float f, int i) {
    }
}
