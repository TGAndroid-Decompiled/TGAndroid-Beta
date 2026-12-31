package defpackage;

import java.io.Serializable;
public final class mp4 extends v2 {
    public final byte d = 0;
    public final Serializable e;

    public mp4(vr5 vr5Var, int i) {
        super(vr5Var.size(), i);
        this.e = vr5Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((Iterable[]) serializable)[i].iterator();
            default:
                return ((vr5) serializable).get(i);
        }
    }

    public mp4(int i, Iterable[] iterableArr) {
        super(i, 0);
        this.e = iterableArr;
    }
}
