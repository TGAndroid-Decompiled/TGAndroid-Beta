package defpackage;

import java.util.ArrayList;
public final class g44 extends n8f {
    public final ol a;

    public g44(ol olVar) {
        this.a = olVar;
    }

    @Override
    public final void a(Throwable th) {
        ((k44) this.a.b).d(th);
    }

    @Override
    public final void b(qra qraVar) {
        ol olVar = this.a;
        olVar.c = qraVar;
        olVar.a = new ab7((qra) olVar.c, new q6g((byte) 19), ((k44) olVar.b).h);
        k44 k44Var = (k44) olVar.b;
        ArrayList arrayList = new ArrayList();
        k44Var.a.writeLock().lock();
        try {
            k44Var.c = (byte) 1;
            arrayList.addAll(k44Var.b);
            k44Var.b.clear();
            k44Var.a.writeLock().unlock();
            k44Var.d.post(new i44(arrayList, k44Var.c, null));
        } catch (Throwable th) {
            k44Var.a.writeLock().unlock();
            throw th;
        }
    }
}
