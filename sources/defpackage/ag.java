package defpackage;
public final class ag implements we {
    public final byte a;
    public final cxc b;
    public final boolean[] c;

    public ag(byte b, cxc cxcVar, boolean[] zArr) {
        this.a = b;
        this.b = cxcVar;
        this.c = zArr;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                cxcVar.a(Boolean.TRUE);
                zArr[0] = true;
                efVar.dismiss();
                return;
        }
    }
}
