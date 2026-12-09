package defpackage;
public final class c4b implements glc {
    public final byte a = 1;
    public final s5b b;
    public final int c;
    public final glc d;
    public final boolean[] e;
    public final glc f;

    public c4b(s5b s5bVar, int i, glc glcVar, boolean[] zArr, glc glcVar2) {
        this.b = s5bVar;
        this.c = i;
        this.d = glcVar;
        this.e = zArr;
        this.f = glcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        glc glcVar = this.f;
        boolean[] zArr = this.e;
        glc glcVar2 = this.d;
        int i = this.c;
        s5b s5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    s5bVar.P();
                }
                if (glcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    glcVar2.a(str);
                }
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    s5bVar.P();
                }
                if (glcVar2 != null) {
                    glcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (glcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    glcVar.a(str);
                    return;
                }
                return;
        }
    }

    public c4b(s5b s5bVar, boolean[] zArr, int i, glc glcVar, glc glcVar2) {
        this.b = s5bVar;
        this.e = zArr;
        this.c = i;
        this.d = glcVar;
        this.f = glcVar2;
    }
}
