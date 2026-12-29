package defpackage;
public final class l20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public l20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final m20 a() {
        if (!this.a && (this.b || this.c)) {
            rfe.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new m20(this);
    }

    public l20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
