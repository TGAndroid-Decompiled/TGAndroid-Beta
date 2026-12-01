package defpackage;
public final class eqf extends gqf {
    @Override
    public final void a(long j, Object obj) {
        tnf tnfVar = (tnf) ((lpf) orf.g(obj, j));
        if (tnfVar.a) {
            tnfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        lpf lpfVar = (lpf) orf.g(obj, j);
        lpf lpfVar2 = (lpf) orf.g(obj2, j);
        int size = lpfVar.size();
        int size2 = lpfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((tnf) lpfVar).a) {
                lpfVar = lpfVar.zzg(size2 + size);
            }
            lpfVar.addAll(lpfVar2);
        }
        if (size > 0) {
            lpfVar2 = lpfVar;
        }
        orf.i(obj, j, lpfVar2);
    }
}
