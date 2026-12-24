package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class r9b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final ry0[] c;

    public r9b(ry0[] ry0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = ry0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ry0[] ry0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                ry0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                bm.g3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                bm.x1(editTextBoldCursor);
                ry0VarArr[0].dismiss();
                return;
            default:
                bm.x1(editTextBoldCursor);
                ry0VarArr[0].dismiss();
                return;
        }
    }

    public r9b(EditTextBoldCursor editTextBoldCursor, ry0[] ry0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = ry0VarArr;
    }
}
