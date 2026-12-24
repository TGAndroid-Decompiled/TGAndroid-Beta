package defpackage;
public final class tc1 extends jm0 {
    public final byte s;

    public tc1(int i, k0c k0cVar) {
        super(i, k0cVar);
        this.s = (byte) 2;
    }

    @Override
    public final int P0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.P0();
        }
    }

    @Override
    public final int P1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.P1();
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
    public final int r0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.r0();
        }
    }

    public tc1(k0c k0cVar, int i, float f, byte b) {
        super(f, i, k0cVar);
        this.s = b;
    }
}
