package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class t5c implements y94, nhc, ohc {
    public final l6c a;

    public t5c(l6c l6cVar) {
        this.a = l6cVar;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        l6c l6cVar = this.a;
        boolean z = false;
        if (!l6cVar.K.k3 && !l6cVar.y.k3) {
            Object obj = cdcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = l6cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cdc cdcVar = (cdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        l6c l6cVar = this.a;
        if (l6cVar.n) {
            ihc ihcVar = l6cVar.j0;
            if (ihcVar != null) {
                ihcVar.a(Long.valueOf(cdcVar.C), Boolean.FALSE);
            }
        } else if (cdcVar.C == -2) {
            Runnable runnable = l6cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            ihc ihcVar2 = l6cVar.h0;
            if (ihcVar2 != null) {
                ihcVar2.a(Integer.valueOf(cdcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.e();
    }

    @Override
    public final void D(float f, int i) {
    }
}
