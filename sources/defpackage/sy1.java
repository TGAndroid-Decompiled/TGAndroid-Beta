package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends be7 {
    public final byte H0;
    public final Object I0;

    public sy1(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                return;
            default:
                w22 w22Var = (w22) obj;
                a22 a22Var = w22Var.U1;
                w22Var.Z1 = j;
                a22Var.setEffect(j);
                return;
        }
    }
}
