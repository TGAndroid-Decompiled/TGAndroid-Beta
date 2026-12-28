package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ry1 extends vc7 {
    public final byte H0;
    public final Object I0;

    public ry1(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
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
                v22 v22Var = (v22) obj;
                z12 z12Var = v22Var.U1;
                v22Var.Z1 = j;
                z12Var.setEffect(j);
                return;
        }
    }
}
