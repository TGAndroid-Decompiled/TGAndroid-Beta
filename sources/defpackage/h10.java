package defpackage;
public final class h10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public h10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final i10 a() {
        if (!this.a && (this.b || this.c)) {
            jnb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new i10(this);
    }

    public h10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
