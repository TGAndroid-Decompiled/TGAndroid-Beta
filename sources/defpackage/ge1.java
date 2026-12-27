package defpackage;
public final class ge1 extends xn0 {
    public final byte s;

    public ge1(int i, krd krdVar) {
        super(i, krdVar);
        this.s = (byte) 2;
    }

    @Override
    public final int E1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.E1();
        }
    }

    @Override
    public final int G0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.G0();
        }
    }

    @Override
    public final boolean c() {
        switch (this.s) {
            case 0:
            case 1:
                return true;
            default:
                return super.c();
        }
    }

    @Override
    public final int m0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.m0();
        }
    }

    public ge1(krd krdVar, int i, float f, byte b) {
        super(f, i, krdVar);
        this.s = b;
    }
}
