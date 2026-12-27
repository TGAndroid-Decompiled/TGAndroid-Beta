package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class t4e implements ag4, ohe, phe {
    public final m5e a;

    public t4e(m5e m5eVar) {
        this.a = m5eVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        m5e m5eVar = this.a;
        boolean z = false;
        if (!m5eVar.N.n3 && !m5eVar.y.n3) {
            Object obj = lceVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = m5eVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        m5e m5eVar = this.a;
        if (m5eVar.n) {
            jhe jheVar = m5eVar.m0;
            if (jheVar != null) {
                jheVar.a(Long.valueOf(lceVar.C), Boolean.FALSE);
            }
        } else if (lceVar.C == -2) {
            Runnable runnable = m5eVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            jhe jheVar2 = m5eVar.k0;
            if (jheVar2 != null) {
                jheVar2.a(Integer.valueOf(lceVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void e0(float f, int i) {
    }
}
