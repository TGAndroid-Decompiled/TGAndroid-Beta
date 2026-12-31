package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tc5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final bf b;
    public final EditTextBoldCursor c;
    public final Object d;

    public tc5(Object obj, bf bfVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = bfVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        bf bfVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((rd5) ((aa2) obj).c).g1(null, bfVar, editTextBoldCursor, true);
                return;
            default:
                ((rd5) ((uc5) obj).q1.c).g1(null, bfVar, editTextBoldCursor, true);
                return;
        }
    }
}
