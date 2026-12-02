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
                ol.u1(editTextBoldCursor);
                return;
            case 1:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 2:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 3:
                ol.F3(editTextBoldCursor);
                return;
            case 4:
                ol.F3(editTextBoldCursor);
                return;
            case 5:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 6:
                ol.F3(editTextBoldCursor);
                return;
            case 7:
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            default:
                editTextBoldCursor.requestFocus();
                editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                ol.F3(editTextBoldCursor);
                return;
        }
    }
}
