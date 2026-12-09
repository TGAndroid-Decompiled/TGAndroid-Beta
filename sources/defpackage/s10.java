package defpackage;
public final class s10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public s10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final t10 a() {
        if (!this.a && (this.b || this.c)) {
            bqb.d("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new t10(this);
    }

    public s10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
