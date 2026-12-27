package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class in implements Runnable {
    public final byte a;
    public final ln b;
    public final ArrayList c;
    public final HashSet d;

    public in(ln lnVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = lnVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        ln lnVar = this.b;
        switch (b) {
            case 0:
                an.h3(new in(lnVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                lnVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    u5d u5dVar = new u5d();
                    u5dVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(lnVar.e).sendRequest(u5dVar, new jn(lnVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
