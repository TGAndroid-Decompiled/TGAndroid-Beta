package defpackage;
public final class t74 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public t74(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j94 j94Var = ((u74) obj).J;
                try {
                    zh6 zh6Var = new zh6(j94Var.T.getContext(), 0, f);
                    zh6Var.a = i;
                    j94Var.U.v0(zh6Var);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                pja pjaVar = (pja) obj;
                try {
                    zh6 zh6Var2 = new zh6(pjaVar.l0.getContext(), 0, f);
                    zh6Var2.a = i;
                    pjaVar.v0.v0(zh6Var2);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
