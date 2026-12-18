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
                cm.w1(editTextBoldCursor);
                return;
            case 1:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            case 2:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            case 3:
                cm.H3(editTextBoldCursor);
                return;
            case 4:
                cm.H3(editTextBoldCursor);
                return;
            case 5:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            case 6:
                cm.H3(editTextBoldCursor);
                return;
            case 7:
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                cm.H3(editTextBoldCursor);
                return;
        }
    }
}
