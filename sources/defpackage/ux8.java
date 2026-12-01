package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class ux8 implements Runnable {
    public final byte a;
    public final yka b;

    public ux8(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                u1b u1bVar = ykaVar.e;
                u1bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = u1bVar.a;
                reorderstargiftcollections.peer = fg7.s1(i).j1(u1bVar.b);
                ArrayList arrayList = u1bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                u1bVar.j();
                return;
            case 1:
                ykaVar.setReorderingCollections(true);
                return;
            case 2:
                ykaVar.a();
                return;
            default:
                ykaVar.p();
                return;
        }
    }
}
