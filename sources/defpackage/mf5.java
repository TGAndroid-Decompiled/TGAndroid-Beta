package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mf5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ze b;
    public final EditTextBoldCursor c;
    public final Object d;

    public mf5(Object obj, ze zeVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = zeVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ze zeVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((rf5) obj).b.g1(null, zeVar, editTextBoldCursor, true);
                return;
            default:
                ((nf5) obj).q1.b.g1(null, zeVar, editTextBoldCursor, true);
                return;
        }
    }
}
