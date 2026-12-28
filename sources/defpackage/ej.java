package defpackage;
public final class ej implements re {
    public final byte a;
    public final d8f b;
    public final boolean[] c;

    public ej(byte b, d8f d8fVar, boolean[] zArr) {
        this.a = b;
        this.b = d8fVar;
        this.c = zArr;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                d8fVar.a(Boolean.TRUE);
                zArr[0] = true;
                zeVar.dismiss();
                return;
        }
    }
}
