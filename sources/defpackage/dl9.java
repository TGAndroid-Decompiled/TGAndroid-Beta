package defpackage;
public final class dl9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ubf c;

    public dl9(h7b h7bVar, boolean[] zArr, ubf ubfVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = ubfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && ubfVar != null) {
                    zArr[0] = true;
                    ubfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && ubfVar != null) {
                    zArr[0] = true;
                    ubfVar.a(Boolean.TRUE);
                }
                nm.i3(new ln6((byte) 21), 220L);
                return;
            default:
                if (!zArr[0] && ubfVar != null) {
                    ubfVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public dl9(byte b, ubf ubfVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = ubfVar;
    }
}
