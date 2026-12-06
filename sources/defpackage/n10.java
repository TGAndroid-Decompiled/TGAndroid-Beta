package defpackage;
public final class n10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public n10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final o10 a() {
        if (!this.a && (this.b || this.c)) {
            fpb.c("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new o10(this);
    }

    public n10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
