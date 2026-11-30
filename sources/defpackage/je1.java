package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class je1 extends EditTextBoldCursor {
    public final byte N1;
    public final ke1 O1;

    public je1(ke1 ke1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = ke1Var;
    }

    @Override
    public final trb getResourcesProvider() {
        byte b = this.N1;
        ke1 ke1Var = this.O1;
        switch (b) {
            case 0:
                return ke1Var.d;
            default:
                return ke1Var.d;
        }
    }
}
