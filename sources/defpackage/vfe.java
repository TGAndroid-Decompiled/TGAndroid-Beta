package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class vfe implements Runnable {
    public final wfe a;

    public vfe(wfe wfeVar) {
        this.a = wfeVar;
    }

    @Override
    public final void run() {
        wfe wfeVar = this.a;
        int i = wfeVar.a;
        ArrayList arrayList = wfeVar.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tLMethod.id.add(kq7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new en7(this, arrayList2, (byte) 20));
        }
    }
}
