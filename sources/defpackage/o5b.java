package defpackage;
public final class o5b extends b0c implements k15 {
    @Override
    public final p13 create(Object obj, p13 p13Var) {
        return new b0c(2, p13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        rde rdeVar = rde.a;
        ((o5b) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
        return rdeVar;
    }
}
