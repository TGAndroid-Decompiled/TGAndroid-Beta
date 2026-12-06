package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class djc implements Runnable {
    public final ejc a;

    public djc(ejc ejcVar) {
        this.a = ejcVar;
    }

    @Override
    public final void run() {
        ejc ejcVar = this.a;
        int i = ejcVar.a;
        ArrayList arrayList = ejcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(qh7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new sc((byte) 0), new ff7(this, arrayList2, (byte) 18));
        }
    }
}
