package defpackage;
public final class g25 implements Runnable {
    public final byte a;
    public final a35 b;
    public final glc c;

    public g25(a35 a35Var, glc glcVar, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = glcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
            case 1:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
            default:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                return;
        }
    }
}
