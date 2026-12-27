package defpackage;
public final class prh extends rrh {
    @Override
    public final void a(long j, Object obj) {
        dph dphVar = (dph) ((wqh) zsh.g(obj, j));
        if (dphVar.a) {
            dphVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        wqh wqhVar = (wqh) zsh.g(obj, j);
        wqh wqhVar2 = (wqh) zsh.g(obj2, j);
        int size = wqhVar.size();
        int size2 = wqhVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((dph) wqhVar).a) {
                wqhVar = wqhVar.zzg(size2 + size);
            }
            wqhVar.addAll(wqhVar2);
        }
        if (size > 0) {
            wqhVar2 = wqhVar;
        }
        zsh.i(obj, j, wqhVar2);
    }
}
