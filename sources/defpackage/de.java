package defpackage;
public final class de implements ed {
    public final byte a;
    public final phc b;
    public final boolean[] c;

    public de(byte b, phc phcVar, boolean[] zArr) {
        this.a = b;
        this.b = phcVar;
        this.c = zArr;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                phcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                return;
        }
    }
}
