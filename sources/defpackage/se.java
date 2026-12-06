package defpackage;
public final class se implements td {
    public final byte a;
    public final mkc b;
    public final boolean[] c;

    public se(byte b, mkc mkcVar, boolean[] zArr) {
        this.a = b;
        this.b = mkcVar;
        this.c = zArr;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                mkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                wdVar.dismiss();
                return;
        }
    }
}
