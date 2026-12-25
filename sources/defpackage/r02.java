package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class r02 extends qj7 {
    public final byte H0;
    public final Object I0;

    public r02(Object obj, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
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
                y42 y42Var = (y42) obj;
                a42 a42Var = y42Var.U1;
                y42Var.Z1 = j;
                a42Var.setEffect(j);
                return;
        }
    }
}
