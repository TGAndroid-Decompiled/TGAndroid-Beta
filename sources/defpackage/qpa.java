package defpackage;
public final class qpa extends ajb implements vu4 {
    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new ajb(2, hx2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fgf fgfVar = fgf.a;
        ((qpa) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        return fgfVar;
    }
}
