package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class jy8 implements Runnable {
    public final byte a;
    public final sja b;

    public jy8(sja sjaVar, byte b) {
        this.a = b;
        this.b = sjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sja sjaVar = this.b;
        switch (b) {
            case 0:
                b0b b0bVar = sjaVar.e;
                b0bVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.order = new ArrayList<>();
                int i = b0bVar.a;
                tLMethod.peer = gg7.w1(i).n1(b0bVar.b);
                ArrayList arrayList = b0bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod.order.add(Integer.valueOf(((kxc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                b0bVar.j();
                return;
            case 1:
                sjaVar.setReorderingCollections(true);
                return;
            case 2:
                sjaVar.a();
                return;
            default:
                sjaVar.s();
                return;
        }
    }
}
