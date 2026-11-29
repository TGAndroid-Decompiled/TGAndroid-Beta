package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class uv8 implements Runnable {
    public final byte a;
    public final xia b;

    public uv8(xia xiaVar, byte b) {
        this.a = b;
        this.b = xiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                uza uzaVar = xiaVar.e;
                uzaVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = uzaVar.a;
                reorderstargiftcollections.peer = ye7.t1(i).k1(uzaVar.b);
                ArrayList arrayList = uzaVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                uzaVar.j();
                return;
            case 1:
                xiaVar.setReorderingCollections(true);
                return;
            case 2:
                xiaVar.a();
                return;
            default:
                xiaVar.p();
                return;
        }
    }
}
