package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pm implements Runnable {
    public final byte a;
    public final sm b;
    public final ArrayList c;
    public final HashSet d;

    public pm(sm smVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = smVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        sm smVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new pm(smVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                smVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(smVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new qm(smVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
