package defpackage;
public final class ee implements fd {
    public final byte a;
    public final ngc b;
    public final boolean[] c;

    public ee(byte b, ngc ngcVar, boolean[] zArr) {
        this.a = b;
        this.b = ngcVar;
        this.c = zArr;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                ngcVar.a(Boolean.TRUE);
                zArr[0] = true;
                idVar.dismiss();
                return;
        }
    }
}
