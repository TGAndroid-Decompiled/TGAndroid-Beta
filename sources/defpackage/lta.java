package defpackage;
public final class lta extends hnb implements jv4 {
    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new hnb(2, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        vgc vgcVar = vgc.a;
        ((lta) create((pp4) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        return vgcVar;
    }
}
