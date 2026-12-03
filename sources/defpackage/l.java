package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class l implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;

    public l(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                pl.v1(editTextBoldCursor);
                return;
            case 1:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 2:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 3:
                pl.G3(editTextBoldCursor);
                return;
            case 4:
                pl.G3(editTextBoldCursor);
                return;
            case 5:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 6:
                pl.G3(editTextBoldCursor);
                return;
            case 7:
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                pl.G3(editTextBoldCursor);
                return;
        }
    }
}
