package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class lv8 implements Runnable {
    public final byte a;
    public final pia b;

    public lv8(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                mza mzaVar = piaVar.e;
                mzaVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = mzaVar.a;
                reorderstargiftcollections.peer = ce7.s1(i).j1(mzaVar.b);
                ArrayList arrayList = mzaVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                mzaVar.j();
                return;
            case 1:
                piaVar.setReorderingCollections(true);
                return;
            case 2:
                piaVar.a();
                return;
            default:
                piaVar.p();
                return;
        }
    }
}
