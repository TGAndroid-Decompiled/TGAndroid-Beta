package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class m29 implements Runnable {
    public final byte a;
    public final mpa b;

    public m29(mpa mpaVar, byte b) {
        this.a = b;
        this.b = mpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mpa mpaVar = this.b;
        switch (b) {
            case 0:
                u6b u6bVar = mpaVar.e;
                u6bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = u6bVar.a;
                reorderstargiftcollections.peer = mj7.s1(i).j1(u6bVar.b);
                ArrayList arrayList = u6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                u6bVar.j();
                return;
            case 1:
                mpaVar.setReorderingCollections(true);
                return;
            case 2:
                mpaVar.a();
                return;
            default:
                mpaVar.s();
                return;
        }
    }
}
