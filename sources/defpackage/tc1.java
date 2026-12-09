package defpackage;
public final class tc1 extends jm0 {
    public final byte s;

    public tc1(int i, iwb iwbVar) {
        super(i, iwbVar);
        this.s = (byte) 2;
    }

    @Override
    public final int C0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.C0();
        }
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

    public tc1(iwb iwbVar, int i, float f, byte b) {
        super(iwbVar, i, f);
        this.s = b;
    }
}
