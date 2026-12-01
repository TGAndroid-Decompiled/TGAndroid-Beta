package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ve1 extends EditTextBoldCursor {
    public final byte N1;
    public final we1 O1;

    public ve1(we1 we1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = we1Var;
    }

    @Override
    public final vsb getResourcesProvider() {
        byte b = this.N1;
        we1 we1Var = this.O1;
        switch (b) {
            case 0:
                return we1Var.d;
            default:
                return we1Var.d;
        }
    }
}
