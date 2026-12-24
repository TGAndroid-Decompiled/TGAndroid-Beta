package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getCustomEmojiDocuments;
public final class kn implements Runnable {
    public final byte a;
    public final nn b;
    public final ArrayList c;
    public final HashSet d;

    public kn(nn nnVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = nnVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new kn(nnVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                nnVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLMethod_messages_getCustomEmojiDocuments tLMethod_messages_getCustomEmojiDocuments = new TLMethod_messages_getCustomEmojiDocuments();
                    tLMethod_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(nnVar.e).sendRequest(tLMethod_messages_getCustomEmojiDocuments, new ln(nnVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
