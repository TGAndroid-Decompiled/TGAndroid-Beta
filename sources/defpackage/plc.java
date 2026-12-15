package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class plc implements Runnable {
    public final qlc a;

    public plc(qlc qlcVar) {
        this.a = qlcVar;
    }

    @Override
    public final void run() {
        qlc qlcVar = this.a;
        int i = qlcVar.a;
        ArrayList arrayList = qlcVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(mj7.s1(i).j1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new tc((byte) 0), new ch7(this, arrayList2, (byte) 18));
        }
    }
}
