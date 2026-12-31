package defpackage;
public final class ps0 extends z77 {
    public final byte D3;

    public ps0(int i, fac facVar, z77 z77Var, boolean z, boolean z2) {
        super(i, facVar, z77Var, z, z2);
        this.D3 = (byte) 12;
    }

    @Override
    public final boolean A5() {
        switch (this.D3) {
            case 10:
            case 11:
            case 12:
                return false;
            default:
                return super.A5();
        }
    }

    @Override
    public final boolean E5() {
        switch (this.D3) {
            case 5:
                return false;
            default:
                return super.E5();
        }
    }

    @Override
    public final float L1() {
        switch (this.D3) {
            case 0:
                return this.m.h;
            case 9:
                return this.m.h;
            default:
                return super.L1();
        }
    }

    @Override
    public final boolean c4() {
        switch (this.D3) {
            case 5:
                return true;
            default:
                return super.c4();
        }
    }

    @Override
    public final boolean s(boolean z, iqb iqbVar) {
        switch (this.D3) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
                return false;
            case 5:
            default:
                return super.s(z, iqbVar);
        }
    }

    public ps0(int i, fac facVar, boolean z, boolean z2, byte b) {
        super(i, facVar, z, z2);
        this.D3 = b;
    }

    public ps0(int i, e0d e0dVar, byte b) {
        super(i, e0dVar);
        this.D3 = b;
    }
}
