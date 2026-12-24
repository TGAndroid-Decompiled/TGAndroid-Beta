package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class phb implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final i01[] c;

    public phb(i01[] i01VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = i01VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i01[] i01VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                i01VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                cn.g3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                cn.x1(editTextBoldCursor);
                i01VarArr[0].dismiss();
                return;
            default:
                cn.x1(editTextBoldCursor);
                i01VarArr[0].dismiss();
                return;
        }
    }

    public phb(EditTextBoldCursor editTextBoldCursor, i01[] i01VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = i01VarArr;
    }
}
