package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class b1b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final sy0[] c;

    public b1b(sy0[] sy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = sy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy0[] sy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                pm.h3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                pm.x1(editTextBoldCursor);
                sy0VarArr[0].dismiss();
                return;
            default:
                pm.x1(editTextBoldCursor);
                sy0VarArr[0].dismiss();
                return;
        }
    }

    public b1b(EditTextBoldCursor editTextBoldCursor, sy0[] sy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = sy0VarArr;
    }
}
