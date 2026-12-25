package defpackage;
public final class ke1 extends ao0 {
    public final byte s;

    public ke1(int i, z6c z6cVar) {
        super(i, z6cVar);
        this.s = (byte) 2;
    }

    @Override
    public final int A1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.A1();
        }
    }

    @Override
    public final int E0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.E0();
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
    public final int j0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.j0();
        }
    }

    public ke1(z6c z6cVar, int i, float f, byte b) {
        super(f, i, z6cVar);
        this.s = b;
    }
}
