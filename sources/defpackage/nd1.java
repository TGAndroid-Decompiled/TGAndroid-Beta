package defpackage;
public final class nd1 extends an0 {
    public final byte s;

    public nd1(int i, f6c f6cVar) {
        super(i, f6cVar);
        this.s = (byte) 2;
    }

    @Override
    public final int C1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.C1();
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
    public final int O() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.O();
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

    public nd1(f6c f6cVar, int i, float f, byte b) {
        super(f, i, f6cVar);
        this.s = b;
    }
}
