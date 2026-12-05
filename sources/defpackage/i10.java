package defpackage;
public final class i10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public i10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final j10 a() {
        if (!this.a && (this.b || this.c)) {
            xob.c("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
        return new j10(this);
    }

    public i10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
