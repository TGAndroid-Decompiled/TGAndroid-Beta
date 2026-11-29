package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class u3c implements v94, pfc, qfc {
    public final m4c a;

    public u3c(m4c m4cVar) {
        this.a = m4cVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.e();
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        m4c m4cVar = this.a;
        boolean z = false;
        if (!m4cVar.K.k3 && !m4cVar.y.k3) {
            Object obj = ebcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = m4cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        m4c m4cVar = this.a;
        if (m4cVar.n) {
            kfc kfcVar = m4cVar.j0;
            if (kfcVar != null) {
                kfcVar.a(Long.valueOf(ebcVar.C), Boolean.FALSE);
            }
        } else if (ebcVar.C == -2) {
            Runnable runnable = m4cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            kfc kfcVar2 = m4cVar.h0;
            if (kfcVar2 != null) {
                kfcVar2.a(Integer.valueOf(ebcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
