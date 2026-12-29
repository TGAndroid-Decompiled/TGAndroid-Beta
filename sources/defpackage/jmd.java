package defpackage;

import org.telegram.tgnet.TLRPC;
public abstract class jmd {
    public static TLRPC.Document a(TLRPC.MessageMedia messageMedia) {
        if (!messageMedia.alt_documents.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return messageMedia.alt_documents.get(0);
            }
        }
        return messageMedia.document;
    }
}
