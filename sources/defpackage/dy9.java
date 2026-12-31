package defpackage;

import org.telegram.tgnet.TLObject;
public final class dy9 {
    public final String a;
    public final byte b;
    public final TLObject c;

    public dy9(String str, TLObject tLObject, byte b) {
        this.b = b;
        this.c = tLObject;
        this.a = str;
    }

    public final String a() {
        switch (this.b) {
            case 0:
                return rf6.M0(2131742955, null);
            default:
                return rf6.M0(2131754814, null);
        }
    }
}
