package defpackage;
public final class de implements ed {
    public final byte a;
    public final vhc b;
    public final boolean[] c;

    public de(byte b, vhc vhcVar, boolean[] zArr) {
        this.a = b;
        this.b = vhcVar;
        this.c = zArr;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                vhcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                return;
        }
    }
}
