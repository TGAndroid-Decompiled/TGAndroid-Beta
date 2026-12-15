package defpackage;
public final class r10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public r10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final s10 a() {
        if (!this.a && (this.b || this.c)) {
            vrb.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new s10(this);
    }

    public r10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
