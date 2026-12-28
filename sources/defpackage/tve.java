package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class tve implements kc4, b8f, c8f {
    public final nwe a;

    public tve(nwe nweVar) {
        this.a = nweVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.e();
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        nwe nweVar = this.a;
        boolean z = false;
        if (!nweVar.N.n3 && !nweVar.y.n3) {
            Object obj = d3fVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = nweVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        nwe nweVar = this.a;
        if (nweVar.n) {
            w7f w7fVar = nweVar.m0;
            if (w7fVar != null) {
                w7fVar.a(Long.valueOf(d3fVar.C), Boolean.FALSE);
            }
        } else if (d3fVar.C == -2) {
            Runnable runnable = nweVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            w7f w7fVar2 = nweVar.k0;
            if (w7fVar2 != null) {
                w7fVar2.a(Integer.valueOf(d3fVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}
