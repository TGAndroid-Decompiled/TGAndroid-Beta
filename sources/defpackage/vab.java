package defpackage;
public final class vab implements Runnable {
    public final byte a;
    public final meb b;
    public final long c;

    public vab(meb mebVar, long j, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.Y1(j);
                return;
            case 1:
                mebVar.Y1(j);
                return;
            case 2:
                tab tabVar = mebVar.y3;
                mebVar.D2(1, true, null);
                if (j > 0) {
                    cn.r(tabVar);
                    cn.g3(tabVar);
                    return;
                }
                return;
            case 3:
                mebVar.Y1(j);
                return;
            case 4:
                sib sibVar = new sib(mebVar.getContext(), mebVar.K0, this.c, 10, null, new abb(mebVar, new boolean[]{false}, (byte) 9), 0L);
                sibVar.setOnDismissListener(new dcb(mebVar, (byte) 0));
                sibVar.show();
                return;
            case 5:
                mebVar.Y1(j);
                return;
            case 6:
                mebVar.U1(j);
                return;
            case 7:
                mebVar.Y1(j);
                return;
            case 8:
                mebVar.U1(j);
                return;
            case 9:
                mebVar.Y1(j);
                return;
            case 10:
                mebVar.U1(j);
                return;
            case 11:
                mebVar.Y1(j);
                return;
            default:
                mebVar.U1(j);
                return;
        }
    }
}
