package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.TLMethod_messages_getCustomEmojiDocuments;
public final class lm implements Runnable {
    public final byte a;
    public final mm b;
    public final ArrayList c;
    public final TLObject d;

    public lm(mm mmVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mmVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        mm mmVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new lm(mmVar, arrayList, tLObject, (byte) 1));
                return;
            default:
                int i = mmVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    en7.a0(i).a.b(new im(mmVar, arrayList2, (byte) 1));
                    mmVar.d(arrayList2);
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        TLMethod_messages_getCustomEmojiDocuments tLMethod_messages_getCustomEmojiDocuments = new TLMethod_messages_getCustomEmojiDocuments();
                        tLMethod_messages_getCustomEmojiDocuments.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getCustomEmojiDocuments, new km(mmVar, arrayList3, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
