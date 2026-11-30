package defpackage;
public final class de implements ed {
    public final byte a;
    public final gfc b;
    public final boolean[] c;

    public de(byte b, gfc gfcVar, boolean[] zArr) {
        this.a = b;
        this.b = gfcVar;
        this.c = zArr;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                gfcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                return;
        }
    }
}
