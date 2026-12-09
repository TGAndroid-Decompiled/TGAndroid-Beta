package defpackage;
public final class gj9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final glc c;

    public gj9(s5b s5bVar, boolean[] zArr, glc glcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = glcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && glcVar != null) {
                    zArr[0] = true;
                    glcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && glcVar != null) {
                    zArr[0] = true;
                    glcVar.a(Boolean.TRUE);
                }
                bm.g3(new lm6((byte) 20), 220L);
                return;
            default:
                if (!zArr[0] && glcVar != null) {
                    glcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public gj9(byte b, glc glcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = glcVar;
    }
}
