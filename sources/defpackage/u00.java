package defpackage;
public final class u00 {
    public boolean a;
    public boolean b;
    public boolean c;

    public u00() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final v00 a() {
        if (!this.a && (this.b || this.c)) {
            nmb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new v00(this);
    }

    public u00(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
