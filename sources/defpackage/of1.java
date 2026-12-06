package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class of1 extends EditTextBoldCursor {
    public final byte N1;
    public final pf1 O1;

    public of1(pf1 pf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = pf1Var;
    }

    @Override
    public final nvb getResourcesProvider() {
        byte b = this.N1;
        pf1 pf1Var = this.O1;
        switch (b) {
            case 0:
                return pf1Var.d;
            default:
                return pf1Var.d;
        }
    }
}
