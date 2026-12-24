package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class plc implements hg4, iyc, jyc {
    public final imc a;

    public plc(imc imcVar) {
        this.a = imcVar;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        imc imcVar = this.a;
        boolean z = false;
        if (!imcVar.N.n3 && !imcVar.y.n3) {
            Object obj = htcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = imcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        imc imcVar = this.a;
        if (imcVar.n) {
            dyc dycVar = imcVar.m0;
            if (dycVar != null) {
                dycVar.a(Long.valueOf(htcVar.C), Boolean.FALSE);
            }
        } else if (htcVar.C == -2) {
            Runnable runnable = imcVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            dyc dycVar2 = imcVar.k0;
            if (dycVar2 != null) {
                dycVar2.a(Integer.valueOf(htcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.e();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
