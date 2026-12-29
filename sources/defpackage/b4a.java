package defpackage;

import org.telegram.tgnet.TLObject;
public final class b4a {
    public final String a;
    public final byte b;
    public final TLObject c;

    public b4a(String str, TLObject tLObject, byte b) {
        this.b = b;
        this.c = tLObject;
        this.a = str;
    }

    public final String a() {
        switch (this.b) {
            case 0:
                return fj6.M0(2131742957, null);
            default:
                return fj6.M0(2131754814, null);
        }
    }
}
