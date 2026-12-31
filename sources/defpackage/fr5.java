package defpackage;

import org.telegram.tgnet.TLObject;
public final class fr5 {
    public final TLObject a;
    public s8d b;
    public final byte c;
    public final boolean d;
    public boolean e;

    public fr5(int i, TLObject tLObject) {
        boolean z;
        this.a = tLObject;
        this.c = i;
        if ((tLObject instanceof s8d) && ((s8d) tLObject).self) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
