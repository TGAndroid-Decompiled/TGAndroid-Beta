package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class py1 extends r87 {
    public final byte E0;
    public final Object F0;

    public py1(Object obj, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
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
                o22 o22Var = (o22) obj;
                v12 v12Var = o22Var.F2;
                o22Var.K2 = j;
                v12Var.setEffect(j);
                return;
        }
    }
}
