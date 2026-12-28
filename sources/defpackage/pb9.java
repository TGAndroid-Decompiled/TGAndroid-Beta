package defpackage;

import org.telegram.tgnet.TLObject;
public final class pb9 {
    public final TLObject a;
    public final long b;
    public int c;

    public pb9(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof qzc) {
            this.b = ((qzc) tLObject).id;
        } else if (tLObject instanceof tub) {
            this.b = -((tub) tLObject).id;
        }
    }
}
