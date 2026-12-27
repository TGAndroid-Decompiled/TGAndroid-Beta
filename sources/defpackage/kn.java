package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kn implements Runnable {
    public final byte a;
    public final ln b;
    public final ArrayList c;
    public final TLObject d;

    public kn(ln lnVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = lnVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        ln lnVar = this.b;
        switch (b) {
            case 0:
                an.h3(new kn(lnVar, arrayList, tLObject, (byte) 1));
                return;
            default:
                int i = lnVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    at7.b0(i).a.b(new hn(lnVar, arrayList2, (byte) 1));
                    lnVar.d(arrayList2);
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        u5d u5dVar = new u5d();
                        u5dVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(u5dVar, new jn(lnVar, arrayList3, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
