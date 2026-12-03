package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ry1 extends ua7 {
    public final byte E0;
    public final Object F0;

    public ry1(Object obj, Context context, stb stbVar, byte b) {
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
                x22 x22Var = (x22) obj;
                z12 z12Var = x22Var.R1;
                x22Var.W1 = j;
                z12Var.setEffect(j);
                return;
        }
    }
}
