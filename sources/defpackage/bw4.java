package defpackage;
public final class bw4 extends u2 {
    public final byte d = 1;
    public final Iterable e;

    public bw4(b16 b16Var, int i) {
        super(b16Var.size(), i);
        this.e = b16Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((cw4) iterable).a[i].iterator();
            default:
                return ((b16) iterable).get(i);
        }
    }

    public bw4(cw4 cw4Var, int i) {
        super(i, 0);
        this.e = cw4Var;
    }
}
