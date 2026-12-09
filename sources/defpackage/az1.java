package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class az1 extends pc7 {
    public final byte E0;
    public final Object F0;

    public az1(Object obj, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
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
                f32 f32Var = (f32) obj;
                h22 h22Var = f32Var.R1;
                f32Var.W1 = j;
                h22Var.setEffect(j);
                return;
        }
    }
}
