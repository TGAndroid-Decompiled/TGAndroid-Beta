package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class f6b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final vy0[] c;

    public f6b(vy0[] vy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = vy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy0[] vy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                am.f3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                am.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                return;
            default:
                am.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                return;
        }
    }

    public f6b(EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = vy0VarArr;
    }
}
