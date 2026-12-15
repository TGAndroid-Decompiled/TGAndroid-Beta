package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class jm implements Runnable {
    public final byte a;
    public final mm b;
    public final ArrayList c;
    public final HashSet d;

    public jm(mm mmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = mmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        mm mmVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new jm(mmVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                mmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(mmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new km(mmVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
