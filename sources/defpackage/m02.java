package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m02 extends vj7 {
    public final byte H0;
    public final Object I0;

    public m02(Object obj, Context context, krd krdVar, byte b) {
        super(context, krdVar);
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
                t42 t42Var = (t42) obj;
                v32 v32Var = t42Var.U1;
                t42Var.Z1 = j;
                v32Var.setEffect(j);
                return;
        }
    }
}
