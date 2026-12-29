package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class caf implements Runnable {
    public final fs6 a;

    public caf(fs6 fs6Var) {
        this.a = fs6Var;
    }

    @Override
    public final void run() {
        fs6 fs6Var = this.a;
        int i = fs6Var.b;
        ArrayList arrayList = (ArrayList) fs6Var.e;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                tLMethod.id.add(mk7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new fh7(this, arrayList2, (byte) 21));
        }
    }
}
