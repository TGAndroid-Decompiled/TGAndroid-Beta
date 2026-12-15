package defpackage;
public final class awa extends zpb implements gw4 {
    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zpb(2, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        mjc mjcVar = mjc.a;
        ((awa) create((kq4) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        return mjcVar;
    }
}
