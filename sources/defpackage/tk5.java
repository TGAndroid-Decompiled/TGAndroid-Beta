package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tk5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ef b;
    public final EditTextBoldCursor c;
    public final Object d;

    public tk5(Object obj, ef efVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = efVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ef efVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((al5) obj).b.g1(null, efVar, editTextBoldCursor, true);
                return;
            default:
                ((vk5) obj).q1.b.g1(null, efVar, editTextBoldCursor, true);
                return;
        }
    }
}
