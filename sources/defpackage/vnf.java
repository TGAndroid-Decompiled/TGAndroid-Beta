package defpackage;
public final class vnf extends xnf {
    @Override
    public final void a(long j, Object obj) {
        klf klfVar = (klf) ((cnf) fpf.g(obj, j));
        if (klfVar.a) {
            klfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        cnf cnfVar = (cnf) fpf.g(obj, j);
        cnf cnfVar2 = (cnf) fpf.g(obj2, j);
        int size = cnfVar.size();
        int size2 = cnfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((klf) cnfVar).a) {
                cnfVar = cnfVar.zzg(size2 + size);
            }
            cnfVar.addAll(cnfVar2);
        }
        if (size > 0) {
            cnfVar2 = cnfVar;
        }
        fpf.i(obj, j, cnfVar2);
    }
}
