package defpackage;
public final class hl0 extends ayd {
    public final int c;
    public final int d;

    public hl0(ayd aydVar, int i, int i2) {
        super(aydVar);
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void a(im0 im0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i < i2) {
                if (i == 0 || (i == 31 && i2 <= 62)) {
                    im0Var.b(31, 5);
                    if (i2 > 62) {
                        im0Var.b(i2 - 31, 16);
                    } else if (i == 0) {
                        im0Var.b(Math.min(i2, 31), 5);
                    } else {
                        im0Var.b(i2 - 31, 5);
                    }
                }
                im0Var.b(bArr[this.c + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        int i = this.c;
        sb.append(i);
        sb.append("::");
        sb.append((i + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
