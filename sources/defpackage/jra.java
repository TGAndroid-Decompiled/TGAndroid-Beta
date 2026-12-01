package defpackage;
public final class jra extends blb implements gu4 {
    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new blb(2, dy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        lec lecVar = lec.a;
        ((jra) create((mo4) obj, (dy2) obj2)).invokeSuspend(lecVar);
        return lecVar;
    }
}
