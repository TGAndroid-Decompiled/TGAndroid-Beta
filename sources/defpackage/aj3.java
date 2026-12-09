package defpackage;
public final class aj3 implements fl7 {
    public final byte a;
    public final bm3 b;

    public aj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                bm3Var.W1 = z;
                xi7.f1().edit().putBoolean("askAboutContacts", bm3Var.W1).apply();
                bm3Var.B2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                bm3Var.W1 = z;
                xi7.f1().edit().putBoolean("askAboutContacts", bm3Var.W1).commit();
                bm3Var.B2(false);
                return;
        }
    }
}
