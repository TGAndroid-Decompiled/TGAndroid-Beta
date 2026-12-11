package defpackage;
public final class pua extends hob implements rv4 {
    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new hob(2, dz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        mhc mhcVar = mhc.a;
        ((pua) create((vp4) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        return mhcVar;
    }
}
