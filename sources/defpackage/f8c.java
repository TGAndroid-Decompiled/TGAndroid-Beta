package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class f8c implements sa4, dkc, ekc {
    public final x8c a;

    public f8c(x8c x8cVar) {
        this.a = x8cVar;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        x8c x8cVar = this.a;
        boolean z = false;
        if (!x8cVar.K.k3 && !x8cVar.y.k3) {
            Object obj = rfcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = x8cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        x8c x8cVar = this.a;
        if (x8cVar.n) {
            yjc yjcVar = x8cVar.j0;
            if (yjcVar != null) {
                yjcVar.a(Long.valueOf(rfcVar.C), Boolean.FALSE);
            }
        } else if (rfcVar.C == -2) {
            Runnable runnable = x8cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            yjc yjcVar2 = x8cVar.h0;
            if (yjcVar2 != null) {
                yjcVar2.a(Integer.valueOf(rfcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
