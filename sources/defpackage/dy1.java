package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dy1 extends aa7 {
    public final byte E0;
    public final Object F0;

    public dy1(Object obj, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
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
                j22 j22Var = (j22) obj;
                l12 l12Var = j22Var.R1;
                j22Var.W1 = j;
                l12Var.setEffect(j);
                return;
        }
    }
}
