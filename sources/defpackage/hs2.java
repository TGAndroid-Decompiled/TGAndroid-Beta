package defpackage;
public final class hs2 implements ys7 {
    public final byte a;
    public final ef b;
    public final long c;
    public final boolean d;
    public final f38 e;

    public hs2(f38 f38Var, ef efVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = f38Var;
        this.b = efVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ef efVar = this.b;
        f38 f38Var = this.e;
        switch (b) {
            case 0:
                js2 js2Var = (js2) f38Var;
                efVar.dismiss();
                if (j != 0) {
                    js2Var.b = -j;
                    js2Var.c = js2Var.getMessagesController().N0(Long.valueOf(j));
                    js2Var.h0(j2, z);
                    return;
                }
                return;
            default:
                qt2 qt2Var = (qt2) f38Var;
                efVar.dismiss();
                if (j != 0) {
                    qt2Var.B0(pq7.v1(qt2Var.a).N0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}
