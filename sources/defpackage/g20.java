package defpackage;
public final class g20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public g20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final h20 a() {
        if (!this.a && (this.b || this.c)) {
            une.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new h20(this);
    }

    public g20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
