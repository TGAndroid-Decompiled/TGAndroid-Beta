package defpackage;
public final class k59 implements n8f {
    public final byte a;
    public boolean b = false;
    public boolean c = false;
    public kf4 d;
    public final nz7 e;

    public k59(nz7 nz7Var, byte b) {
        this.a = b;
        this.e = nz7Var;
    }

    @Override
    public final n8f b(String str) {
        byte b = this.a;
        nz7 nz7Var = this.e;
        switch (b) {
            case 0:
                if (!this.b) {
                    this.b = true;
                    ((i59) nz7Var).i(this.d, str, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((hag) nz7Var).c(this.d, str, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 2:
                if (!this.b) {
                    this.b = true;
                    ((xag) nz7Var).c(this.d, str, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 3:
                if (!this.b) {
                    this.b = true;
                    ((vkg) nz7Var).c(this.d, str, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            default:
                if (!this.b) {
                    this.b = true;
                    ((zmg) nz7Var).c(this.d, str, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
        }
    }

    @Override
    public final n8f c(boolean z) {
        byte b = this.a;
        nz7 nz7Var = this.e;
        switch (b) {
            case 0:
                if (!this.b) {
                    this.b = true;
                    ((i59) nz7Var).c(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((hag) nz7Var).h(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 2:
                if (!this.b) {
                    this.b = true;
                    ((xag) nz7Var).h(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 3:
                if (!this.b) {
                    this.b = true;
                    ((vkg) nz7Var).h(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            default:
                if (!this.b) {
                    this.b = true;
                    ((zmg) nz7Var).h(this.d, z ? 1 : 0, this.c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
        }
    }
}
