package defpackage;
public final class j0b implements ihc {
    public final byte a = 0;
    public final boolean[] b;
    public final ihc c;
    public final phc d;

    public j0b(phc phcVar, boolean[] zArr, ihc ihcVar) {
        this.d = phcVar;
        this.b = zArr;
        this.c = ihcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        phc phcVar = this.d;
        ihc ihcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (phcVar != null) {
                    phcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ihcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ihcVar.a(str, l);
                if (phcVar != null) {
                    phcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public j0b(boolean[] zArr, ihc ihcVar, phc phcVar) {
        this.b = zArr;
        this.c = ihcVar;
        this.d = phcVar;
    }
}
