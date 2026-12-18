package defpackage;
public final class b20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public b20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final c20 a() {
        if (!this.a && (this.b || this.c)) {
            wzb.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new c20(this);
    }

    public b20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
