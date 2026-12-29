package defpackage;
public final class hwa extends lqb implements lx4 {
    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new lqb(2, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        a8f a8fVar = a8f.a;
        ((hwa) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        return a8fVar;
    }
}
