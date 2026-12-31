package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rx1 extends w97 {
    public final byte H0;
    public final Object I0;

    public rx1(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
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
                s12 s12Var = (s12) obj;
                w02 w02Var = s12Var.U1;
                s12Var.Z1 = j;
                w02Var.setEffect(j);
                return;
        }
    }
}
