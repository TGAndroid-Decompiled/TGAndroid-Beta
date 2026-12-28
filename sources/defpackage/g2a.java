package defpackage;

import org.telegram.tgnet.TLObject;
public final class g2a {
    public final String a;
    public final byte b;
    public final TLObject c;

    public g2a(String str, TLObject tLObject, byte b) {
        this.b = b;
        this.c = tLObject;
        this.a = str;
    }

    public final String a() {
        switch (this.b) {
            case 0:
                return ki6.M0(2131742992, null);
            default:
                return ki6.M0(2131754814, null);
        }
    }
}
