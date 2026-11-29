package defpackage;

import java.util.ArrayList;
public final class iy3 extends ene {
    public final tk a;

    public iy3(tk tkVar) {
        this.a = tkVar;
    }

    @Override
    public final void a(Throwable th) {
        ((my3) this.a.b).d(th);
    }

    @Override
    public final void b(nba nbaVar) {
        tk tkVar = this.a;
        tkVar.c = nbaVar;
        tkVar.a = new si2((nba) tkVar.c, new yk2((byte) 19), ((my3) tkVar.b).h);
        my3 my3Var = (my3) tkVar.b;
        ArrayList arrayList = new ArrayList();
        my3Var.a.writeLock().lock();
        try {
            my3Var.c = (byte) 1;
            arrayList.addAll(my3Var.b);
            my3Var.b.clear();
            my3Var.a.writeLock().unlock();
            my3Var.d.post(new ky3(arrayList, my3Var.c, null));
        } catch (Throwable th) {
            my3Var.a.writeLock().unlock();
            throw th;
        }
    }
}
