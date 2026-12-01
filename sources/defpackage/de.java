package defpackage;
public final class de implements ed {
    public final byte a;
    public final shc b;
    public final boolean[] c;

    public de(byte b, shc shcVar, boolean[] zArr) {
        this.a = b;
        this.b = shcVar;
        this.c = zArr;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                shcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                return;
        }
    }
}
