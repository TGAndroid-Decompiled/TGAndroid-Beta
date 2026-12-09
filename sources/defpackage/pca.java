package defpackage;
public final class pca implements Runnable {
    public final byte a;
    public final yca b;

    public pca(yca ycaVar, byte b) {
        this.a = b;
        this.b = ycaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yca ycaVar = this.b;
        switch (b) {
            case 0:
                ycaVar.V0(false);
                return;
            case 1:
                ycaVar.V0(true);
                return;
            case 2:
                h3b h3bVar = new h3b(ycaVar.getContext(), ycaVar.P1, ycaVar.Q1, ycaVar.H0, null);
                long j = ycaVar.T1.id;
                String str = ycaVar.W1;
                h3bVar.i3 = true;
                s5b.v(h3bVar.a, false).H(j, new jp9(h3bVar, str, (byte) 10));
                return;
            case 3:
                p00.W0(ycaVar.H0, ycaVar.getContext(), ycaVar.T1);
                return;
            case 4:
                new o7b(ycaVar.getContext(), ycaVar.H0).show();
                return;
            default:
                ycaVar.dismiss();
                return;
        }
    }
}
