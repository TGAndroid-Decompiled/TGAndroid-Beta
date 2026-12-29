package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class o39 implements Runnable {
    public final byte a;
    public final eqa b;

    public o39(eqa eqaVar, byte b) {
        this.a = b;
        this.b = eqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                x6b x6bVar = eqaVar.e;
                x6bVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.order = new ArrayList<>();
                int i = x6bVar.a;
                tLMethod.peer = mk7.w1(i).n1(x6bVar.b);
                ArrayList arrayList = x6bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod.order.add(Integer.valueOf(((atc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                x6bVar.j();
                return;
            case 1:
                eqaVar.setReorderingCollections(true);
                return;
            case 2:
                eqaVar.a();
                return;
            default:
                eqaVar.s();
                return;
        }
    }
}
