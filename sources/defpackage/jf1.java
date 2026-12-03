package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jf1 extends EditTextBoldCursor {
    public final byte N1;
    public final kf1 O1;

    public jf1(kf1 kf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = kf1Var;
    }

    @Override
    public final stb getResourcesProvider() {
        byte b = this.N1;
        kf1 kf1Var = this.O1;
        switch (b) {
            case 0:
                return kf1Var.d;
            default:
                return kf1Var.d;
        }
    }
}
