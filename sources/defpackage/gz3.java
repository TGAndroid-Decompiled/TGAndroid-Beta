package defpackage;

import java.util.ArrayList;
public final class gz3 extends vqe {
    public final bk a;

    public gz3(bk bkVar) {
        this.a = bkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((kz3) this.a.b).d(th);
    }

    @Override
    public final void b(hea heaVar) {
        bk bkVar = this.a;
        bkVar.c = heaVar;
        bkVar.a = new bj2((hea) bkVar.c, new hl2((byte) 19), ((kz3) bkVar.b).h);
        kz3 kz3Var = (kz3) bkVar.b;
        ArrayList arrayList = new ArrayList();
        kz3Var.a.writeLock().lock();
        try {
            kz3Var.c = (byte) 1;
            arrayList.addAll(kz3Var.b);
            kz3Var.b.clear();
            kz3Var.a.writeLock().unlock();
            kz3Var.d.post(new iz3(arrayList, kz3Var.c, null));
        } catch (Throwable th) {
            kz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
