package defpackage;
public final class jtf extends ltf {
    @Override
    public final void a(long j, Object obj) {
        yqf yqfVar = (yqf) ((qsf) tuf.g(obj, j));
        if (yqfVar.a) {
            yqfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        qsf qsfVar = (qsf) tuf.g(obj, j);
        qsf qsfVar2 = (qsf) tuf.g(obj2, j);
        int size = qsfVar.size();
        int size2 = qsfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((yqf) qsfVar).a) {
                qsfVar = qsfVar.zzg(size2 + size);
            }
            qsfVar.addAll(qsfVar2);
        }
        if (size > 0) {
            qsfVar2 = qsfVar;
        }
        tuf.i(obj, j, qsfVar2);
    }
}
