package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eb5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final hd b;
    public final EditTextBoldCursor c;
    public final Object d;

    public eb5(Object obj, hd hdVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = hdVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        hd hdVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((kb5) obj).b.f1(null, hdVar, editTextBoldCursor, true);
                return;
            default:
                ((fb5) obj).n1.b.f1(null, hdVar, editTextBoldCursor, true);
                return;
        }
    }
}
