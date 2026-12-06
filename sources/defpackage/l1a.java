package defpackage;
public class l1a extends c2 implements yz2 {
    public final bz2 e;

    public l1a(bz2 bz2Var, oz2 oz2Var) {
        super(oz2Var, true);
        this.e = bz2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        nfc.c(lye.a(this.e), g7e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(g7e.a(obj));
    }

    @Override
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.e;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }
}
