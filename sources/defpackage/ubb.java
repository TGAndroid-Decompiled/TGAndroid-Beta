package defpackage;
public final class ubb implements Runnable {
    public final byte a;
    public final geb b;
    public final hoc c;

    public ubb(geb gebVar, hoc hocVar, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = hocVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hoc hocVar = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                kq7.w1(gebVar.a).f4(hocVar.updates, false);
                return;
            default:
                kq7.w1(gebVar.a).f4(hocVar.updates, false);
                return;
        }
    }
}
