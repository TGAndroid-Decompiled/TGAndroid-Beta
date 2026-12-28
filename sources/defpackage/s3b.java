package defpackage;
public final class s3b implements w7f {
    public final byte a = 0;
    public final boolean[] b;
    public final w7f c;
    public final d8f d;

    public s3b(d8f d8fVar, boolean[] zArr, w7f w7fVar) {
        this.d = d8fVar;
        this.b = zArr;
        this.c = w7fVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        d8f d8fVar = this.d;
        w7f w7fVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                w7fVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                w7fVar.a(str, l);
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public s3b(boolean[] zArr, w7f w7fVar, d8f d8fVar) {
        this.b = zArr;
        this.c = w7fVar;
        this.d = d8fVar;
    }
}
