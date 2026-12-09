package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sf1 extends EditTextBoldCursor {
    public final byte N1;
    public final tf1 O1;

    public sf1(tf1 tf1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = tf1Var;
    }

    @Override
    public final iwb getResourcesProvider() {
        byte b = this.N1;
        tf1 tf1Var = this.O1;
        switch (b) {
            case 0:
                return tf1Var.d;
            default:
                return tf1Var.d;
        }
    }
}
