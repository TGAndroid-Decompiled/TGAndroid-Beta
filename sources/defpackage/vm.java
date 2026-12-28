package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class vm implements Runnable {
    public final byte a;
    public final ym b;
    public final ArrayList c;
    public final HashSet d;

    public vm(ym ymVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = ymVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        ym ymVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vm(ymVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                ymVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    vxd vxdVar = new vxd();
                    vxdVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(ymVar.e).sendRequest(vxdVar, new wm(ymVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
