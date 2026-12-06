package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class cm implements Runnable {
    public final byte a;
    public final fm b;
    public final ArrayList c;
    public final HashSet d;

    public cm(fm fmVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = fmVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        fm fmVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new cm(fmVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                fmVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(fmVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new dm(fmVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
