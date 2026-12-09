package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class q19 implements Runnable {
    public final byte a;
    public final goa b;

    public q19(goa goaVar, byte b) {
        this.a = b;
        this.b = goaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        goa goaVar = this.b;
        switch (b) {
            case 0:
                i5b i5bVar = goaVar.e;
                i5bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = i5bVar.a;
                reorderstargiftcollections.peer = xi7.s1(i).j1(i5bVar.b);
                ArrayList arrayList = i5bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                i5bVar.j();
                return;
            case 1:
                goaVar.setReorderingCollections(true);
                return;
            case 2:
                goaVar.a();
                return;
            default:
                goaVar.s();
                return;
        }
    }
}
