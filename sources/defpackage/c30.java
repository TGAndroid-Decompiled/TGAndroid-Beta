package defpackage;
public final class c30 {
    public boolean a;
    public boolean b;
    public boolean c;

    public c30() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final d30 a() {
        if (!this.a && (this.b || this.c)) {
            w5c.h("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new d30(this);
    }

    public c30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
