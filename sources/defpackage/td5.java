package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class td5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ce b;
    public final EditTextBoldCursor c;
    public final Object d;

    public td5(Object obj, ce ceVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ceVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ce ceVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((zd5) obj).b.f1(null, ceVar, editTextBoldCursor, true);
                return;
            default:
                ((ud5) obj).n1.b.f1(null, ceVar, editTextBoldCursor, true);
                return;
        }
    }
}
