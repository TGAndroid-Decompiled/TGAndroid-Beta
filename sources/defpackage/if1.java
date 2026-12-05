package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class if1 extends EditTextBoldCursor {
    public final byte N1;
    public final jf1 O1;

    public if1(jf1 jf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = jf1Var;
    }

    @Override
    public final hvb getResourcesProvider() {
        byte b = this.N1;
        jf1 jf1Var = this.O1;
        switch (b) {
            case 0:
                return jf1Var.d;
            default:
                return jf1Var.d;
        }
    }
}
