package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class te5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final de b;
    public final EditTextBoldCursor c;
    public final Object d;

    public te5(Object obj, de deVar, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                ((ze5) obj).b.f1(null, deVar, editTextBoldCursor, true);
                return;
            default:
                ((ue5) obj).n1.b.f1(null, deVar, editTextBoldCursor, true);
                return;
        }
    }
}
