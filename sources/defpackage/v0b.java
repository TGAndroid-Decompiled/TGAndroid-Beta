package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class v0b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final my0[] c;

    public v0b(my0[] my0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = my0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        my0[] my0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                my0VarArr[0].w0(true);
                editTextBoldCursor.requestFocus();
                hm.c3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                hm.t1(editTextBoldCursor);
                my0VarArr[0].dismiss();
                return;
            default:
                hm.t1(editTextBoldCursor);
                my0VarArr[0].dismiss();
                return;
        }
    }

    public v0b(EditTextBoldCursor editTextBoldCursor, my0[] my0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = my0VarArr;
    }
}
