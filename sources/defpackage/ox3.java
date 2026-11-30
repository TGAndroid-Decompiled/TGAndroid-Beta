package defpackage;

import java.util.ArrayList;
public final class ox3 extends qoe {
    public final tj a;

    public ox3(tj tjVar) {
        this.a = tjVar;
    }

    @Override
    public final void a(Throwable th) {
        ((sx3) this.a.b).d(th);
    }

    @Override
    public final void b(nca ncaVar) {
        tj tjVar = this.a;
        tjVar.c = ncaVar;
        tjVar.a = new vz6((nca) tjVar.c, new ak2((byte) 19), ((sx3) tjVar.b).h);
        sx3 sx3Var = (sx3) tjVar.b;
        ArrayList arrayList = new ArrayList();
        sx3Var.a.writeLock().lock();
        try {
            sx3Var.c = (byte) 1;
            arrayList.addAll(sx3Var.b);
            sx3Var.b.clear();
            sx3Var.a.writeLock().unlock();
            sx3Var.d.post(new qx3(arrayList, sx3Var.c, null));
        } catch (Throwable th) {
            sx3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
