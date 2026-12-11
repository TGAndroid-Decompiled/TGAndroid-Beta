package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class f19 implements Runnable {
    public final byte a;
    public final aoa b;

    public f19(aoa aoaVar, byte b) {
        this.a = b;
        this.b = aoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aoa aoaVar = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = aoaVar.e;
                e5bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = e5bVar.a;
                reorderstargiftcollections.peer = li7.s1(i).j1(e5bVar.b);
                ArrayList arrayList = e5bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                e5bVar.j();
                return;
            case 1:
                aoaVar.setReorderingCollections(true);
                return;
            case 2:
                aoaVar.a();
                return;
            default:
                aoaVar.s();
                return;
        }
    }
}
