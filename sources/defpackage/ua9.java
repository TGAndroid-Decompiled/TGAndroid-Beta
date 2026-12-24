package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_reorderStarGiftCollections;
public final class ua9 implements Runnable {
    public final byte a;
    public final dza b;

    public ua9(dza dzaVar, byte b) {
        this.a = b;
        this.b = dzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dza dzaVar = this.b;
        switch (b) {
            case 0:
                ogb ogbVar = dzaVar.e;
                ogbVar.getClass();
                TLMethod_payments_reorderStarGiftCollections tLMethod_payments_reorderStarGiftCollections = new TLMethod_payments_reorderStarGiftCollections();
                int i = ogbVar.a;
                tLMethod_payments_reorderStarGiftCollections.peer = pq7.v1(i).m1(ogbVar.b);
                ArrayList arrayList = ogbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod_payments_reorderStarGiftCollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_reorderStarGiftCollections, null);
                ogbVar.j();
                return;
            case 1:
                dzaVar.setReorderingCollections(true);
                return;
            case 2:
                dzaVar.a();
                return;
            default:
                dzaVar.s();
                return;
        }
    }
}
