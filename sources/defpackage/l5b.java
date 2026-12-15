package defpackage;
public final class l5b implements vmc {
    public final byte a = 0;
    public final boolean[] b;
    public final vmc c;
    public final cnc d;

    public l5b(cnc cncVar, boolean[] zArr, vmc vmcVar) {
        this.d = cncVar;
        this.b = zArr;
        this.c = vmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        cnc cncVar = this.d;
        vmc vmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vmcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vmcVar.a(str, l);
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public l5b(boolean[] zArr, vmc vmcVar, cnc cncVar) {
        this.b = zArr;
        this.c = vmcVar;
        this.d = cncVar;
    }
}
