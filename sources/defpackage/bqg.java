package defpackage;
public final class bqg extends yog {
    @Override
    public final void a(long j, Object obj) {
        ((mcg) ((smg) y1h.l(j, obj))).a = false;
    }

    @Override
    public final void b(blg blgVar, blg blgVar2, long j) {
        smg smgVar = (smg) y1h.l(j, blgVar);
        smg smgVar2 = (smg) y1h.l(j, blgVar2);
        int size = smgVar.size();
        int size2 = smgVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((mcg) smgVar).a) {
                smgVar = smgVar.i(size2 + size);
            }
            smgVar.addAll(smgVar2);
        }
        if (size > 0) {
            smgVar2 = smgVar;
        }
        y1h.d(j, blgVar, smgVar2);
    }
}
