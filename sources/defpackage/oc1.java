package defpackage;
public final class oc1 extends em0 {
    public final byte s;

    public oc1(int i, nvb nvbVar) {
        super(i, nvbVar);
        this.s = (byte) 2;
    }

    @Override
    public final int D0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.D0();
        }
    }

    @Override
    public final int D1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.D1();
        }
    }

    @Override
    public final int U() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.U();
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

    public oc1(nvb nvbVar, int i, float f, byte b) {
        super(nvbVar, i, f);
        this.s = b;
    }
}
