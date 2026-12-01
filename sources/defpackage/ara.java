package defpackage;
public final class ara extends um4 {
    public final yqa a;
    public final zqa b;
    public float c = 1.0f;

    public ara(yqa yqaVar, zqa zqaVar) {
        this.a = yqaVar;
        this.b = zqaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
