package defpackage;
public final class uzf extends ryf {
    @Override
    public final void a(long j, Object obj) {
        ((emf) ((lwf) qbg.l(j, obj))).a = false;
    }

    @Override
    public final void b(uuf uufVar, uuf uufVar2, long j) {
        lwf lwfVar = (lwf) qbg.l(j, uufVar);
        lwf lwfVar2 = (lwf) qbg.l(j, uufVar2);
        int size = lwfVar.size();
        int size2 = lwfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((emf) lwfVar).a) {
                lwfVar = lwfVar.i(size2 + size);
            }
            lwfVar.addAll(lwfVar2);
        }
        if (size > 0) {
            lwfVar2 = lwfVar;
        }
        qbg.d(j, uufVar, lwfVar2);
    }
}
