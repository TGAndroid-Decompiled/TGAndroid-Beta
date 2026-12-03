package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ac5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final qd b;
    public final EditTextBoldCursor c;
    public final Object d;

    public ac5(Object obj, qd qdVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = qdVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        qd qdVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((gc5) obj).b.f1(null, qdVar, editTextBoldCursor, true);
                return;
            default:
                ((bc5) obj).n1.b.f1(null, qdVar, editTextBoldCursor, true);
                return;
        }
    }
}
