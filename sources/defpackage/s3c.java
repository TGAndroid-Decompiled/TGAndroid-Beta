package defpackage;

import java.util.Iterator;
public final class s3c implements fd {
    public final u3c a;

    public s3c(u3c u3cVar) {
        this.a = u3cVar;
    }

    @Override
    public final void u(id idVar, int i) {
        x3c x3cVar = this.a.a;
        Iterator it = x3cVar.e.iterator();
        while (it.hasNext()) {
            x3cVar.Y(((Integer) it.next()).intValue());
        }
        x3cVar.e.clear();
        x3cVar.Z();
    }
}
