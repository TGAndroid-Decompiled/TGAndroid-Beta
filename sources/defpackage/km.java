package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class km implements Runnable {
    public final byte a;
    public final nm b;
    public final ArrayList c;
    public final HashSet d;

    public km(nm nmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = nmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new km(nmVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                nmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(nmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new lm(nmVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
