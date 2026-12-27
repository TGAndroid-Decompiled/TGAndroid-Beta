package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class k implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;

    public k(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                an.x1(editTextBoldCursor);
                return;
            case 1:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 2:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 3:
                an.J3(editTextBoldCursor);
                return;
            case 4:
                an.J3(editTextBoldCursor);
                return;
            case 5:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 6:
                an.J3(editTextBoldCursor);
                return;
            case 7:
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                an.J3(editTextBoldCursor);
                return;
        }
    }
}
