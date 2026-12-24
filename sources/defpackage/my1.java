package defpackage;
public final class my1 implements sv3 {
    public boolean a = false;
    public final float b;
    public final oxa c;

    public my1(float f, oxa oxaVar) {
        this.b = f;
        this.c = oxaVar;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
