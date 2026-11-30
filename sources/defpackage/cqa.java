package defpackage;
public final class cqa extends vjb implements kt4 {
    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new vjb(2, kx2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        edc edcVar = edc.a;
        ((cqa) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
        return edcVar;
    }
}
