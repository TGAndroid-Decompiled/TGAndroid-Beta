package defpackage;
public final class jrd extends xrd {
    public final byte b = 0;
    public final Object c;

    public jrd(krd krdVar, krd krdVar2) {
        super(krdVar2);
        this.c = krdVar;
    }

    @Override
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((krd) obj).q(1);
                return;
            default:
                ((bi0) obj).a(new sw2(16, null, null));
                return;
        }
    }

    public jrd(nrd nrdVar, wrd wrdVar, bi0 bi0Var) {
        super(wrdVar);
        this.c = bi0Var;
    }
}
