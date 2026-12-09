package defpackage;

import java.util.ArrayList;
public final class it3 implements Runnable {
    public final byte a;
    public final glc b;
    public final ArrayList c;

    public it3(glc glcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(arrayList);
                return;
            default:
                if (glcVar != null) {
                    glcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
