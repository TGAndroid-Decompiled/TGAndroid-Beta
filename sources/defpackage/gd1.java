package defpackage;
public final class gd1 implements glc {
    public final byte a;
    public final wjb b;

    public gd1(wjb wjbVar, byte b) {
        this.a = b;
        this.b = wjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wjb wjbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                wjbVar.setPeriod(num.intValue());
                glc glcVar = wjbVar.B1;
                if (glcVar != null) {
                    glcVar.a(num);
                    return;
                }
                return;
            default:
                glc glcVar2 = wjbVar.C1;
                if (glcVar2 != null) {
                    glcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
