package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class ljc implements df4, wvc, xvc {
    public final ekc a;

    public ljc(ekc ekcVar) {
        this.a = ekcVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.e();
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        ekc ekcVar = this.a;
        boolean z = false;
        if (!ekcVar.N.o3 && !ekcVar.y.o3) {
            Object obj = zqcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = ekcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ekc ekcVar = this.a;
        if (ekcVar.n) {
            rvc rvcVar = ekcVar.m0;
            if (rvcVar != null) {
                rvcVar.a(Long.valueOf(zqcVar.C), Boolean.FALSE);
            }
        } else if (zqcVar.C == -2) {
            Runnable runnable = ekcVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            rvc rvcVar2 = ekcVar.k0;
            if (rvcVar2 != null) {
                rvcVar2.a(Integer.valueOf(zqcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
