package defpackage;
public final class a30 {
    public boolean a;
    public boolean b;
    public boolean c;

    public a30() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final b30 a() {
        if (!this.a && (this.b || this.c)) {
            dld.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new b30(this);
    }

    public a30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
