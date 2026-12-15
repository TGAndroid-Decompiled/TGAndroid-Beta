package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class i29 implements Runnable {
    public final byte a;
    public final ipa b;

    public i29(ipa ipaVar, byte b) {
        this.a = b;
        this.b = ipaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ipa ipaVar = this.b;
        switch (b) {
            case 0:
                q6b q6bVar = ipaVar.e;
                q6bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = q6bVar.a;
                reorderstargiftcollections.peer = ij7.s1(i).j1(q6bVar.b);
                ArrayList arrayList = q6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                q6bVar.j();
                return;
            case 1:
                ipaVar.setReorderingCollections(true);
                return;
            case 2:
                ipaVar.a();
                return;
            default:
                ipaVar.s();
                return;
        }
    }
}
