package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class df5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final de b;
    public final EditTextBoldCursor c;
    public final Object d;

    public df5(Object obj, de deVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = deVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        de deVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((kf5) obj).b.g1(null, deVar, editTextBoldCursor, true);
                return;
            default:
                ((ff5) obj).n1.b.g1(null, deVar, editTextBoldCursor, true);
                return;
        }
    }
}
