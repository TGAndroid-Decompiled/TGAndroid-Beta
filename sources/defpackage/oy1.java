package defpackage;
public final class oy1 implements gw3 {
    public boolean a = false;
    public final float b;
    public final rva c;

    public oy1(float f, rva rvaVar) {
        this.b = f;
        this.c = rvaVar;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
