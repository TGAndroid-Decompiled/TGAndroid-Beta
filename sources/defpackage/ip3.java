package defpackage;
public final class ip3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final glc c;

    public ip3(glc glcVar, String str) {
        this.c = glcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                glcVar.a(str);
                return;
            default:
                bm.f3(new rz8(glcVar, b79.c(str, bm.M(240.0f), b74.M, 0.75f, null), (byte) 19));
                return;
        }
    }

    public ip3(String str, glc glcVar) {
        this.b = str;
        this.c = glcVar;
    }
}
