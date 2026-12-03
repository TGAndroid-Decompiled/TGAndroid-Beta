package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class qy8 implements Runnable {
    public final byte a;
    public final sla b;

    public qy8(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                s2b s2bVar = slaVar.e;
                s2bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = s2bVar.a;
                reorderstargiftcollections.peer = ah7.s1(i).j1(s2bVar.b);
                ArrayList arrayList = s2bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                s2bVar.j();
                return;
            case 1:
                slaVar.setReorderingCollections(true);
                return;
            case 2:
                slaVar.a();
                return;
            default:
                slaVar.r();
                return;
        }
    }
}
