package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class uw8 implements Runnable {
    public final byte a;
    public final wja b;

    public uw8(wja wjaVar, byte b) {
        this.a = b;
        this.b = wjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wja wjaVar = this.b;
        switch (b) {
            case 0:
                t0b t0bVar = wjaVar.e;
                t0bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = t0bVar.a;
                reorderstargiftcollections.peer = ef7.s1(i).j1(t0bVar.b);
                ArrayList arrayList = t0bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                t0bVar.j();
                return;
            case 1:
                wjaVar.setReorderingCollections(true);
                return;
            case 2:
                wjaVar.a();
                return;
            default:
                wjaVar.p();
                return;
        }
    }
}
