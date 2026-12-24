package defpackage;
public final class v5b extends i0c implements q15 {
    @Override
    public final x13 create(Object obj, x13 x13Var) {
        return new i0c(2, x13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        nuc nucVar = nuc.a;
        ((v5b) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
        return nucVar;
    }
}
