package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class t3b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final ly0[] c;

    public t3b(ly0[] ly0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ly0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly0[] ly0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                pl.e3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                return;
            default:
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                return;
        }
    }

    public t3b(EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ly0VarArr;
    }
}
