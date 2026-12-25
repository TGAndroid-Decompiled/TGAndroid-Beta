package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.TLMethod_messages_getCustomEmojiDocuments;
public final class mn implements Runnable {
    public final byte a;
    public final nn b;
    public final ArrayList c;
    public final TLObject d;

    public mn(nn nnVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nnVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new mn(nnVar, arrayList, tLObject, (byte) 1));
                return;
            default:
                int i = nnVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    qs7.a0(i).a.b(new jn(nnVar, arrayList2, (byte) 1));
                    nnVar.d(arrayList2);
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        TLMethod_messages_getCustomEmojiDocuments tLMethod_messages_getCustomEmojiDocuments = new TLMethod_messages_getCustomEmojiDocuments();
                        tLMethod_messages_getCustomEmojiDocuments.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getCustomEmojiDocuments, new ln(nnVar, arrayList3, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
