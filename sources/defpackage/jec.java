package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class jec implements Runnable {
    public final kec a;

    public jec(kec kecVar) {
        this.a = kecVar;
    }

    @Override
    public final void run() {
        kec kecVar = this.a;
        int i = kecVar.a;
        ArrayList arrayList = kecVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            TL_stories.TL_stories_getPeerMaxIDs tL_stories_getPeerMaxIDs = new TL_stories.TL_stories_getPeerMaxIDs();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tL_stories_getPeerMaxIDs.id.add(ye7.t1(i).k1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_stories_getPeerMaxIDs, new lc((byte) 0), new yb7(this, arrayList2, (byte) 19));
        }
    }
}
