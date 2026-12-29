package defpackage;

import org.telegram.tgnet.TLObject;
public final class id9 {
    public final TLObject a;
    public final long b;
    public int c;

    public id9(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof k2d) {
            this.b = ((k2d) tLObject).id;
        } else if (tLObject instanceof bxb) {
            this.b = -((bxb) tLObject).id;
        }
    }
}
