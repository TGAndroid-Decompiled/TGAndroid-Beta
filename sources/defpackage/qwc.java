package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerMaxIDs;
public final class qwc implements Runnable {
    public final rwc a;

    public qwc(rwc rwcVar) {
        this.a = rwcVar;
    }

    @Override
    public final void run() {
        rwc rwcVar = this.a;
        int i = rwcVar.a;
        ArrayList arrayList = rwcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TLMethod_stories_getPeerMaxIDs tLMethod_stories_getPeerMaxIDs = new TLMethod_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tLMethod_stories_getPeerMaxIDs.id.add(pq7.v1(i).m1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stories_getPeerMaxIDs, new oc((byte) 0), new nn7(this, arrayList2, (byte) 20));
        }
    }
}
