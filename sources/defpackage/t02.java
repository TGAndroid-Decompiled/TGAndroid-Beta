package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class t02 extends fk7 {
    public final byte H0;
    public final Object I0;

    public t02(Object obj, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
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
                a52 a52Var = (a52) obj;
                c42 c42Var = a52Var.U1;
                a52Var.Z1 = j;
                c42Var.setEffect(j);
                return;
        }
    }
}
