package defpackage;

import java.util.ArrayList;
public final class iz3 extends svh {
    public final bl a;

    public iz3(bl blVar) {
        this.a = blVar;
    }

    @Override
    public final void a(Throwable th) {
        ((mz3) this.a.b).d(th);
    }

    @Override
    public final void b(sca scaVar) {
        bl blVar = this.a;
        blVar.c = scaVar;
        blVar.a = new nw3((sca) blVar.c, new bj5((byte) 20), ((mz3) blVar.b).h);
        mz3 mz3Var = (mz3) blVar.b;
        ArrayList arrayList = new ArrayList();
        mz3Var.a.writeLock().lock();
        try {
            mz3Var.c = (byte) 1;
            arrayList.addAll(mz3Var.b);
            mz3Var.b.clear();
            mz3Var.a.writeLock().unlock();
            mz3Var.d.post(new kz3(arrayList, mz3Var.c, null));
        } catch (Throwable th) {
            mz3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
