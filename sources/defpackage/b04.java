package defpackage;

import java.util.ArrayList;
public final class b04 extends vue {
    public final nk a;

    public b04(nk nkVar) {
        this.a = nkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((f04) this.a.b).d(th);
    }

    @Override
    public final void b(f9d f9dVar) {
        nk nkVar = this.a;
        nkVar.c = f9dVar;
        nkVar.a = new vj2((f9d) nkVar.c, new bm2((byte) 19), ((f04) nkVar.b).h);
        f04 f04Var = (f04) nkVar.b;
        ArrayList arrayList = new ArrayList();
        f04Var.a.writeLock().lock();
        try {
            f04Var.c = (byte) 1;
            arrayList.addAll(f04Var.b);
            f04Var.b.clear();
            f04Var.a.writeLock().unlock();
            f04Var.d.post(new d04(arrayList, f04Var.c, null));
        } catch (Throwable th) {
            f04Var.a.writeLock().unlock();
            throw th;
        }
    }
}
