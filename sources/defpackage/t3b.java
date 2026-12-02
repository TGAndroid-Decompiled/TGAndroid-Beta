package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class t3b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final ky0[] c;

    public t3b(ky0[] ky0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ky0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky0[] ky0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ky0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                ol.d3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                ol.u1(editTextBoldCursor);
                ky0VarArr[0].dismiss();
                return;
            default:
                ol.u1(editTextBoldCursor);
                ky0VarArr[0].dismiss();
                return;
        }
    }

    public t3b(EditTextBoldCursor editTextBoldCursor, ky0[] ky0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ky0VarArr;
    }
}
