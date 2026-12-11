package defpackage;

import java.util.ArrayList;
public final class nz3 extends bte {
    public final mk a;

    public nz3(mk mkVar) {
        this.a = mkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((rz3) this.a.b).d(th);
    }

    @Override
    public final void b(k7d k7dVar) {
        mk mkVar = this.a;
        mkVar.c = k7dVar;
        mkVar.a = new jj2((k7d) mkVar.c, new pl2((byte) 19), ((rz3) mkVar.b).h);
        rz3 rz3Var = (rz3) mkVar.b;
        ArrayList arrayList = new ArrayList();
        rz3Var.a.writeLock().lock();
        try {
            rz3Var.c = (byte) 1;
            arrayList.addAll(rz3Var.b);
            rz3Var.b.clear();
            rz3Var.a.writeLock().unlock();
            rz3Var.d.post(new pz3(arrayList, rz3Var.c, null));
        } catch (Throwable th) {
            rz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
