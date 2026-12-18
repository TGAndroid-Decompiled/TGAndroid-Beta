package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class rfb implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final jz0[] c;

    public rfb(jz0[] jz0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = jz0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz0[] jz0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                jz0VarArr[0].q0(true);
                editTextBoldCursor.requestFocus();
                cm.f3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                cm.w1(editTextBoldCursor);
                jz0VarArr[0].dismiss();
                return;
            default:
                cm.w1(editTextBoldCursor);
                jz0VarArr[0].dismiss();
                return;
        }
    }

    public rfb(EditTextBoldCursor editTextBoldCursor, jz0[] jz0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = jz0VarArr;
    }
}
