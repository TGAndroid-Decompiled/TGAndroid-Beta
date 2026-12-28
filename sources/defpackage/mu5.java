package defpackage;

import org.telegram.tgnet.TLObject;
public final class mu5 {
    public final TLObject a;
    public qzc b;
    public final byte c;
    public final boolean d;
    public boolean e;

    public mu5(int i, TLObject tLObject) {
        boolean z;
        this.a = tLObject;
        this.c = i;
        if ((tLObject instanceof qzc) && ((qzc) tLObject).self) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
