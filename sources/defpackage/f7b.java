package defpackage;
public final class f7b implements vpc {
    public final byte a = 0;
    public final boolean[] b;
    public final vpc c;
    public final cqc d;

    public f7b(cqc cqcVar, boolean[] zArr, vpc vpcVar) {
        this.d = cqcVar;
        this.b = zArr;
        this.c = vpcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        cqc cqcVar = this.d;
        vpc vpcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vpcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vpcVar.a(str, l);
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public f7b(boolean[] zArr, vpc vpcVar, cqc cqcVar) {
        this.b = zArr;
        this.c = vpcVar;
        this.d = cqcVar;
    }
}
