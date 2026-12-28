package defpackage;

import org.telegram.tgnet.TLRPC;
public abstract class ojd {
    public static TLRPC.Document a(TLRPC.MessageMedia messageMedia) {
        if (!messageMedia.alt_documents.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return messageMedia.alt_documents.get(0);
            }
        }
        return messageMedia.document;
    }
}
