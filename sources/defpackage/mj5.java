package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mj5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ee b;
    public final EditTextBoldCursor c;
    public final Object d;

    public mj5(Object obj, ee eeVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = eeVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ee eeVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((sj5) obj).b.f1(null, eeVar, editTextBoldCursor, true);
                return;
            default:
                ((nj5) obj).q1.b.f1(null, eeVar, editTextBoldCursor, true);
                return;
        }
    }
}
