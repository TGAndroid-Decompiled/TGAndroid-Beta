package defpackage;
public final class ox1 implements at3 {
    public boolean a = false;
    public final float b;
    public final ioa c;

    public ox1(float f, ioa ioaVar) {
        this.b = f;
        this.c = ioaVar;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
