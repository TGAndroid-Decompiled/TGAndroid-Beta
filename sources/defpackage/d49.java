package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_reorderStarGiftCollections;
public final class d49 implements Runnable {
    public final byte a;
    public final mra b;

    public d49(mra mraVar, byte b) {
        this.a = b;
        this.b = mraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mra mraVar = this.b;
        switch (b) {
            case 0:
                q8b q8bVar = mraVar.e;
                q8bVar.getClass();
                TLMethod_payments_reorderStarGiftCollections tLMethod_payments_reorderStarGiftCollections = new TLMethod_payments_reorderStarGiftCollections();
                int i = q8bVar.a;
                tLMethod_payments_reorderStarGiftCollections.peer = pk7.u1(i).l1(q8bVar.b);
                ArrayList arrayList = q8bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod_payments_reorderStarGiftCollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_reorderStarGiftCollections, null);
                q8bVar.j();
                return;
            case 1:
                mraVar.setReorderingCollections(true);
                return;
            case 2:
                mraVar.a();
                return;
            default:
                mraVar.s();
                return;
        }
    }
}
