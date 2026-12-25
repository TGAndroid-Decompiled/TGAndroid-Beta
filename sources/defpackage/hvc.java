package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getPeerMaxIDs;
public final class hvc implements Runnable {
    public final ivc a;

    public hvc(ivc ivcVar) {
        this.a = ivcVar;
    }

    @Override
    public final void run() {
        ivc ivcVar = this.a;
        int i = ivcVar.a;
        ArrayList arrayList = ivcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TLMethod_stories_getPeerMaxIDs tLMethod_stories_getPeerMaxIDs = new TLMethod_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tLMethod_stories_getPeerMaxIDs.id.add(cq7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stories_getPeerMaxIDs, new oc((byte) 0), new ym7(this, arrayList2, (byte) 20));
        }
    }
}
