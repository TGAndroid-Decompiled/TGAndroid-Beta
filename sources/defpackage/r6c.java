package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class r6c implements ta4, oic, pic {
    public final j7c a;

    public r6c(j7c j7cVar) {
        this.a = j7cVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        j7c j7cVar = this.a;
        boolean z = false;
        if (!j7cVar.K.k3 && !j7cVar.y.k3) {
            Object obj = cecVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = j7cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        j7c j7cVar = this.a;
        if (j7cVar.n) {
            jic jicVar = j7cVar.j0;
            if (jicVar != null) {
                jicVar.a(Long.valueOf(cecVar.C), Boolean.FALSE);
            }
        } else if (cecVar.C == -2) {
            Runnable runnable = j7cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            jic jicVar2 = j7cVar.h0;
            if (jicVar2 != null) {
                jicVar2.a(Integer.valueOf(cecVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
