package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class qgb implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final h01[] c;

    public qgb(h01[] h01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = h01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h01[] h01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                cn.g3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                cn.x1(editTextBoldCursor);
                h01VarArr[0].dismiss();
                return;
            default:
                cn.x1(editTextBoldCursor);
                h01VarArr[0].dismiss();
                return;
        }
    }

    public qgb(EditTextBoldCursor editTextBoldCursor, h01[] h01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = h01VarArr;
    }
}
