package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class rdc implements nb4, aqc, bqc {
    public final kec a;

    public rdc(kec kecVar) {
        this.a = kecVar;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        kec kecVar = this.a;
        boolean z = false;
        if (!kecVar.K.k3 && !kecVar.y.k3) {
            Object obj = ykcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = kecVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kec kecVar = this.a;
        if (kecVar.n) {
            vpc vpcVar = kecVar.j0;
            if (vpcVar != null) {
                vpcVar.a(Long.valueOf(ykcVar.C), Boolean.FALSE);
            }
        } else if (ykcVar.C == -2) {
            Runnable runnable = kecVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            vpc vpcVar2 = kecVar.h0;
            if (vpcVar2 != null) {
                vpcVar2.a(Integer.valueOf(ykcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.e();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
