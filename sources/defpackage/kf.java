package defpackage;
public final class kf implements te {
    public final byte a;
    public final yjf b;
    public final boolean[] c;

    public kf(byte b, yjf yjfVar, boolean[] zArr) {
        this.a = b;
        this.b = yjfVar;
        this.c = zArr;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                yjfVar.a(Boolean.TRUE);
                zArr[0] = true;
                bfVar.dismiss();
                return;
        }
    }
}
