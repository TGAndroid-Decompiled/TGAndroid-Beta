package defpackage;
public final class bra extends tm4 {
    public final zqa a;
    public final ara b;
    public float c = 1.0f;

    public bra(zqa zqaVar, ara araVar) {
        this.a = zqaVar;
        this.b = araVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
