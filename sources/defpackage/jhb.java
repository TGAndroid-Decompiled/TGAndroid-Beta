package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class jhb implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final d01[] c;

    public jhb(d01[] d01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = d01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d01[] d01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                an.h3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                return;
            default:
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                return;
        }
    }

    public jhb(EditTextBoldCursor editTextBoldCursor, d01[] d01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = d01VarArr;
    }
}
