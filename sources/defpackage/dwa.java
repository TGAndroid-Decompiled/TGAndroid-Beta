package defpackage;
public final class dwa extends fqb implements jw4 {
    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new fqb(2, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        qjc qjcVar = qjc.a;
        ((dwa) create((lq4) obj, (qz2) obj2)).invokeSuspend(qjcVar);
        return qjcVar;
    }
}
