package defpackage;

import java.util.Iterator;
public final class l2c implements ed {
    public final n2c a;

    public l2c(n2c n2cVar) {
        this.a = n2cVar;
    }

    @Override
    public final void w(hd hdVar, int i) {
        q2c q2cVar = this.a.a;
        Iterator it = q2cVar.e.iterator();
        while (it.hasNext()) {
            q2cVar.X(((Integer) it.next()).intValue());
        }
        q2cVar.e.clear();
        q2cVar.Y();
    }
}
