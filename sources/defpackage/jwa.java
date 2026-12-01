package defpackage;
public final class jwa implements Runnable {
    public final byte a;
    public final wza b;
    public final long c;

    public jwa(wza wzaVar, long j, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.T1(j);
                return;
            case 1:
                wzaVar.T1(j);
                return;
            case 2:
                hwa hwaVar = wzaVar.o3;
                wzaVar.u2(1, true, null);
                if (j > 0) {
                    gl.r(hwaVar);
                    gl.d3(hwaVar);
                    return;
                }
                return;
            case 3:
                wzaVar.T1(j);
                return;
            case 4:
                wzaVar.T1(j);
                return;
            case 5:
                b4b b4bVar = new b4b(wzaVar.getContext(), wzaVar.H0, this.c, 10, null, new bca(wzaVar, new boolean[]{false}, (byte) 22), 0L);
                b4bVar.setOnDismissListener(new rxa(wzaVar, (byte) 0));
                b4bVar.show();
                return;
            case 6:
                wzaVar.P1(j);
                return;
            case 7:
                wzaVar.T1(j);
                return;
            case 8:
                wzaVar.P1(j);
                return;
            case 9:
                wzaVar.T1(j);
                return;
            case 10:
                wzaVar.P1(j);
                return;
            case 11:
                wzaVar.T1(j);
                return;
            default:
                wzaVar.P1(j);
                return;
        }
    }
}
