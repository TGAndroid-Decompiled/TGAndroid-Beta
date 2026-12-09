package defpackage;
public final class ona implements Runnable {
    public final byte a;
    public final kra b;
    public final int c;

    public ona(kra kraVar, int i, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.Y0(i, kraVar.m1, kraVar.y1);
                return;
            case 1:
                kraVar.r1(i, false);
                return;
            case 2:
                kraVar.s1(i);
                return;
            case 3:
                kraVar.Z0(i, kraVar.m1, kraVar.y1);
                return;
            default:
                kraVar.s1(i);
                return;
        }
    }
}
