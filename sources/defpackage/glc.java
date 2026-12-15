package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class glc implements Runnable {
    public final hlc a;

    public glc(hlc hlcVar) {
        this.a = hlcVar;
    }

    @Override
    public final void run() {
        hlc hlcVar = this.a;
        int i = hlcVar.a;
        ArrayList arrayList = hlcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(ij7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new tc((byte) 0), new yg7(this, arrayList2, (byte) 18));
        }
    }
}
