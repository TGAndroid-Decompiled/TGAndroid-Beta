package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class py1 extends fe7 {
    public final byte E0;
    public final Object F0;

    public py1(Object obj, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                return;
            default:
                u22 u22Var = (u22) obj;
                w12 w12Var = u22Var.R1;
                u22Var.W1 = j;
                w12Var.setEffect(j);
                return;
        }
    }
}
