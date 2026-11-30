package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cf4 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final EditTextBoldCursor b;

    public cf4(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                gl.u1(editTextBoldCursor);
                return;
            case 1:
                gl.u1(editTextBoldCursor);
                return;
            case 2:
                gl.u1(editTextBoldCursor);
                return;
            default:
                gl.u1(editTextBoldCursor);
                return;
        }
    }
}
