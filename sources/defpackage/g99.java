package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class g99 implements Runnable {
    public final byte a;
    public final mxa b;

    public g99(mxa mxaVar, byte b) {
        this.a = b;
        this.b = mxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mxa mxaVar = this.b;
        switch (b) {
            case 0:
                qeb qebVar = mxaVar.e;
                qebVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = qebVar.a;
                reorderstargiftcollections.peer = ep7.s1(i).j1(qebVar.b);
                ArrayList arrayList = qebVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                qebVar.j();
                return;
            case 1:
                mxaVar.setReorderingCollections(true);
                return;
            case 2:
                mxaVar.a();
                return;
            default:
                mxaVar.s();
                return;
        }
    }
}
