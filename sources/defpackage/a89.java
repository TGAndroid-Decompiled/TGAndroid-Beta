package defpackage;

import org.telegram.tgnet.TLObject;
public final class a89 {
    public final TLObject a;
    public final long b;
    public int c;

    public a89(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof s8d) {
            this.b = ((s8d) tLObject).id;
        } else if (tLObject instanceof iqb) {
            this.b = -((iqb) tLObject).id;
        }
    }
}
