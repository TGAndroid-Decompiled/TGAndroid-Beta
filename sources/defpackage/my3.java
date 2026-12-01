package defpackage;

import java.util.ArrayList;
public final class my3 extends wpe {
    public final sj a;

    public my3(sj sjVar) {
        this.a = sjVar;
    }

    @Override
    public final void a(Throwable th) {
        ((qy3) this.a.b).d(th);
    }

    @Override
    public final void b(rda rdaVar) {
        sj sjVar = this.a;
        sjVar.c = rdaVar;
        sjVar.a = new ni2((rda) sjVar.c, new tk2((byte) 19), ((qy3) sjVar.b).h);
        qy3 qy3Var = (qy3) sjVar.b;
        ArrayList arrayList = new ArrayList();
        qy3Var.a.writeLock().lock();
        try {
            qy3Var.c = (byte) 1;
            arrayList.addAll(qy3Var.b);
            qy3Var.b.clear();
            qy3Var.a.writeLock().unlock();
            qy3Var.d.post(new oy3(arrayList, qy3Var.c, null));
        } catch (Throwable th) {
            qy3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
