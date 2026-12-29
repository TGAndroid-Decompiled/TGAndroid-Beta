package defpackage;
public final class ej implements re {
    public final byte a;
    public final ubf b;
    public final boolean[] c;

    public ej(byte b, ubf ubfVar, boolean[] zArr) {
        this.a = b;
        this.b = ubfVar;
        this.c = zArr;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                ubfVar.a(Boolean.TRUE);
                zArr[0] = true;
                zeVar.dismiss();
                return;
        }
    }
}
