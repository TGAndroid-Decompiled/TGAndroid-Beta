package defpackage;

import java.util.ArrayList;
public final class lx3 extends ome {
    public final sj a;

    public lx3(sj sjVar) {
        this.a = sjVar;
    }

    @Override
    public final void a(Throwable th) {
        ((px3) this.a.b).d(th);
    }

    @Override
    public final void b(hba hbaVar) {
        sj sjVar = this.a;
        sjVar.c = hbaVar;
        sjVar.a = new uy6((hba) sjVar.c, new zj2((byte) 19), ((px3) sjVar.b).h);
        px3 px3Var = (px3) sjVar.b;
        ArrayList arrayList = new ArrayList();
        px3Var.a.writeLock().lock();
        try {
            px3Var.c = (byte) 1;
            arrayList.addAll(px3Var.b);
            px3Var.b.clear();
            px3Var.a.writeLock().unlock();
            px3Var.d.post(new nx3(arrayList, px3Var.c, null));
        } catch (Throwable th) {
            px3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
