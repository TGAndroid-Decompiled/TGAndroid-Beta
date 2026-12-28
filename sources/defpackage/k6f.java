package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class k6f implements Runnable {
    public final gxe a;

    public k6f(gxe gxeVar) {
        this.a = gxeVar;
    }

    @Override
    public final void run() {
        gxe gxeVar = this.a;
        int i = gxeVar.b;
        ArrayList arrayList = (ArrayList) gxeVar.e;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tLMethod.id.add(gj7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new yf7(this, arrayList2, (byte) 20));
        }
    }
}
