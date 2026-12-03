package defpackage;
public final class jc1 extends am0 {
    public final byte s;

    public jc1(int i, stb stbVar) {
        super(i, stbVar);
        this.s = (byte) 2;
    }

    @Override
    public final int V() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.V();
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
    public final int v0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.v0();
        }
    }

    @Override
    public final int x1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.x1();
        }
    }

    public jc1(stb stbVar, int i, float f, byte b) {
        super(stbVar, i, f);
        this.s = b;
    }
}
