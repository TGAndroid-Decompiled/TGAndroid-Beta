package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class ffc implements Runnable {
    public final gfc a;

    public ffc(gfc gfcVar) {
        this.a = gfcVar;
    }

    @Override
    public final void run() {
        gfc gfcVar = this.a;
        int i = gfcVar.a;
        ArrayList arrayList = gfcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(ef7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new ic((byte) 0), new sc7(this, arrayList2, (byte) 18));
        }
    }
}
