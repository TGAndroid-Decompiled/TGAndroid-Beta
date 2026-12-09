package defpackage;

import java.util.ArrayList;
public final class pz3 extends jte {
    public final nk a;

    public pz3(nk nkVar) {
        this.a = nkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((tz3) this.a.b).d(th);
    }

    @Override
    public final void b(t7d t7dVar) {
        nk nkVar = this.a;
        nkVar.c = t7dVar;
        nkVar.a = new jj2((t7d) nkVar.c, new pl2((byte) 19), ((tz3) nkVar.b).h);
        tz3 tz3Var = (tz3) nkVar.b;
        ArrayList arrayList = new ArrayList();
        tz3Var.a.writeLock().lock();
        try {
            tz3Var.c = (byte) 1;
            arrayList.addAll(tz3Var.b);
            tz3Var.b.clear();
            tz3Var.a.writeLock().unlock();
            tz3Var.d.post(new rz3(arrayList, tz3Var.c, null));
        } catch (Throwable th) {
            tz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
