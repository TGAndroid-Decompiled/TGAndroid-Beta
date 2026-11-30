package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rx1 extends z87 {
    public final byte E0;
    public final Object F0;

    public rx1(Object obj, Context context, trb trbVar, byte b) {
        super(context, trbVar);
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
                s12 s12Var = (s12) obj;
                z02 z02Var = s12Var.F2;
                s12Var.K2 = j;
                z02Var.setEffect(j);
                return;
        }
    }
}
