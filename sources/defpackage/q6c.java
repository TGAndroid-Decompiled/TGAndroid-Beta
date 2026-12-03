package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class q6c implements sa4, nic, oic {
    public final i7c a;

    public q6c(i7c i7cVar) {
        this.a = i7cVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        i7c i7cVar = this.a;
        boolean z = false;
        if (!i7cVar.K.k3 && !i7cVar.y.k3) {
            Object obj = becVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = i7cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        i7c i7cVar = this.a;
        if (i7cVar.n) {
            iic iicVar = i7cVar.j0;
            if (iicVar != null) {
                iicVar.a(Long.valueOf(becVar.C), Boolean.FALSE);
            }
        } else if (becVar.C == -2) {
            Runnable runnable = i7cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            iic iicVar2 = i7cVar.h0;
            if (iicVar2 != null) {
                iicVar2.a(Integer.valueOf(becVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
