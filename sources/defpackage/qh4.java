package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qh4 implements DialogInterface.OnShowListener {
    public final byte a;
    public final EditTextBoldCursor b;

    public qh4(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                bm.f3(new l(editTextBoldCursor, (byte) 1));
                return;
            case 1:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                return;
            case 2:
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                bm.f3(new l(editTextBoldCursor, (byte) 7));
                return;
        }
    }
}
