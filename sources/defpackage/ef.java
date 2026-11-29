package defpackage;
public final class ef implements fe {
    public final byte a;
    public final rfc b;
    public final boolean[] c;

    public ef(byte b, rfc rfcVar, boolean[] zArr) {
        this.a = b;
        this.b = rfcVar;
        this.c = zArr;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                rfcVar.a(Boolean.TRUE);
                zArr[0] = true;
                ieVar.dismiss();
                return;
        }
    }
}
