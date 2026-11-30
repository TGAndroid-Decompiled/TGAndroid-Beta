package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class r4c implements d94, lgc, mgc {
    public final j5c a;

    public r4c(j5c j5cVar) {
        this.a = j5cVar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        j5c j5cVar = this.a;
        boolean z = false;
        if (!j5cVar.K.k3 && !j5cVar.y.k3) {
            Object obj = accVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = j5cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        j5c j5cVar = this.a;
        if (j5cVar.n) {
            ggc ggcVar = j5cVar.j0;
            if (ggcVar != null) {
                ggcVar.a(Long.valueOf(accVar.C), Boolean.FALSE);
            }
        } else if (accVar.C == -2) {
            Runnable runnable = j5cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            ggc ggcVar2 = j5cVar.h0;
            if (ggcVar2 != null) {
                ggcVar2.a(Integer.valueOf(accVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
