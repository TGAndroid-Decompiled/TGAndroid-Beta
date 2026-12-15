package defpackage;

import java.util.ArrayList;
public final class d04 extends fve {
    public final nk a;

    public d04(nk nkVar) {
        this.a = nkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((h04) this.a.b).d(th);
    }

    @Override
    public final void b(o9d o9dVar) {
        nk nkVar = this.a;
        nkVar.c = o9dVar;
        nkVar.a = new vj2((o9d) nkVar.c, new bm2((byte) 19), ((h04) nkVar.b).h);
        h04 h04Var = (h04) nkVar.b;
        ArrayList arrayList = new ArrayList();
        h04Var.a.writeLock().lock();
        try {
            h04Var.c = (byte) 1;
            arrayList.addAll(h04Var.b);
            h04Var.b.clear();
            h04Var.a.writeLock().unlock();
            h04Var.d.post(new f04(arrayList, h04Var.c, null));
        } catch (Throwable th) {
            h04Var.a.writeLock().unlock();
            throw th;
        }
    }
}
