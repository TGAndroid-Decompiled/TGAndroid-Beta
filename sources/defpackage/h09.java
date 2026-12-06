package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class h09 implements Runnable {
    public final byte a;
    public final mna b;

    public h09(mna mnaVar, byte b) {
        this.a = b;
        this.b = mnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mna mnaVar = this.b;
        switch (b) {
            case 0:
                n4b n4bVar = mnaVar.e;
                n4bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = n4bVar.a;
                reorderstargiftcollections.peer = qh7.s1(i).j1(n4bVar.b);
                ArrayList arrayList = n4bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                n4bVar.j();
                return;
            case 1:
                mnaVar.setReorderingCollections(true);
                return;
            case 2:
                mnaVar.a();
                return;
            default:
                mnaVar.s();
                return;
        }
    }
}
