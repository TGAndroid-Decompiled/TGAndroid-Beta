package defpackage;
public final class me1 extends bo0 {
    public final byte s;

    public me1(int i, h8c h8cVar) {
        super(i, h8cVar);
        this.s = (byte) 2;
    }

    @Override
    public final int B1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.B1();
        }
    }

    @Override
    public final int F0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.F0();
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
    public final int k0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.k0();
        }
    }

    public me1(h8c h8cVar, int i, float f, byte b) {
        super(f, i, h8cVar);
        this.s = b;
    }
}
