package defpackage;

import org.telegram.tgnet.TLRPC;
public abstract class toe {
    public static TLRPC.TL_textWithEntities a(String str) {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        return tL_textWithEntities;
    }
}
