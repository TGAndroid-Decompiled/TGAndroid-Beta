package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class fkc implements fg4, axc, bxc {
    public final ykc a;

    public fkc(ykc ykcVar) {
        this.a = ykcVar;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        ykc ykcVar = this.a;
        boolean z = false;
        if (!ykcVar.N.n3 && !ykcVar.y.n3) {
            Object obj = yrcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = ykcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ykc ykcVar = this.a;
        if (ykcVar.n) {
            vwc vwcVar = ykcVar.m0;
            if (vwcVar != null) {
                vwcVar.a(Long.valueOf(yrcVar.C), Boolean.FALSE);
            }
        } else if (yrcVar.C == -2) {
            Runnable runnable = ykcVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            vwc vwcVar2 = ykcVar.k0;
            if (vwcVar2 != null) {
                vwcVar2.a(Integer.valueOf(yrcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.e();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
