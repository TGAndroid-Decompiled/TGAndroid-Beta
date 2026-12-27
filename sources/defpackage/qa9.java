package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class qa9 implements Runnable {
    public final byte a;
    public final uya b;

    public qa9(uya uyaVar, byte b) {
        this.a = b;
        this.b = uyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uya uyaVar = this.b;
        switch (b) {
            case 0:
                igb igbVar = uyaVar.e;
                igbVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.order = new ArrayList<>();
                int i = igbVar.a;
                tLMethod.peer = kq7.w1(i).n1(igbVar.b);
                ArrayList arrayList = igbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                igbVar.j();
                return;
            case 1:
                uyaVar.setReorderingCollections(true);
                return;
            case 2:
                uyaVar.a();
                return;
            default:
                uyaVar.s();
                return;
        }
    }
}
