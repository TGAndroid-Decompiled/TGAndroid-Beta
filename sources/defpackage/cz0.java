package defpackage;

import android.content.DialogInterface;
public final class cz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final glc b;
    public final boolean[] c;

    public cz0(glc glcVar, boolean[] zArr) {
        this.b = glcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    glcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    glcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public cz0(boolean[] zArr, glc glcVar) {
        this.c = zArr;
        this.b = glcVar;
    }
}
