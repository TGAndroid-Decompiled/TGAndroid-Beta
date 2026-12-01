package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class kgc implements Runnable {
    public final lgc a;

    public kgc(lgc lgcVar) {
        this.a = lgcVar;
    }

    @Override
    public final void run() {
        lgc lgcVar = this.a;
        int i = lgcVar.a;
        ArrayList arrayList = lgcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(fg7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new hc((byte) 0), new td7(this, arrayList2, (byte) 18));
        }
    }
}
