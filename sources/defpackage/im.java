package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class im implements Runnable {
    public final byte a;
    public final lm b;
    public final ArrayList c;
    public final HashSet d;

    public im(lm lmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = lmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        lm lmVar = this.b;
        switch (b) {
            case 0:
                am.f3(new im(lmVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                lmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(lmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new jm(lmVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
