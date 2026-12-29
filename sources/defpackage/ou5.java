package defpackage;

import org.telegram.tgnet.TLObject;
public final class ou5 {
    public final TLObject a;
    public k2d b;
    public final byte c;
    public final boolean d;
    public boolean e;

    public ou5(int i, TLObject tLObject) {
        boolean z;
        this.a = tLObject;
        this.c = i;
        if ((tLObject instanceof k2d) && ((k2d) tLObject).self) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
