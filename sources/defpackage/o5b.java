package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class o5b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final qy0[] c;

    public o5b(qy0[] qy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = qy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy0[] qy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                qy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                ul.e3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                ul.v1(editTextBoldCursor);
                qy0VarArr[0].dismiss();
                return;
            default:
                ul.v1(editTextBoldCursor);
                qy0VarArr[0].dismiss();
                return;
        }
    }

    public o5b(EditTextBoldCursor editTextBoldCursor, qy0[] qy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = qy0VarArr;
    }
}
