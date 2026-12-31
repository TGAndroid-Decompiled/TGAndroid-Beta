package defpackage;
public final class hpa extends bn4 {
    public final fpa a;
    public final gpa b;
    public float c = 1.0f;

    public hpa(fpa fpaVar, gpa gpaVar) {
        this.a = fpaVar;
        this.b = gpaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}
