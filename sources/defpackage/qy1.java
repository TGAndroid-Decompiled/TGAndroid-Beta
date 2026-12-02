package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qy1 extends ta7 {
    public final byte E0;
    public final Object F0;

    public qy1(Object obj, Context context, stb stbVar, byte b) {
        super(context, stbVar);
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
                w22 w22Var = (w22) obj;
                y12 y12Var = w22Var.R1;
                w22Var.W1 = j;
                y12Var.setEffect(j);
                return;
        }
    }
}
