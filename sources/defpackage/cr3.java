package defpackage;

import java.util.concurrent.CancellationException;
public abstract class cr3 extends spb {
    public int c;

    public cr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract xy2 d();

    public Throwable f(Object obj) {
        pr2 pr2Var;
        if (obj instanceof pr2) {
            pr2Var = (pr2) obj;
        } else {
            pr2Var = null;
        }
        if (pr2Var == null) {
            return null;
        }
        return pr2Var.a;
    }

    public final void h(Throwable th) {
        zke.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        yec yecVar;
        try {
            xy2 d = d();
            d.getClass();
            ar3 ar3Var = (ar3) d;
            yy2 yy2Var = ar3Var.e;
            Object obj = ar3Var.h;
            kz2 context = yy2Var.getContext();
            Object c = wod.c(context, obj);
            cz5 cz5Var = null;
            if (c != wod.a) {
                yecVar = oke.c(yy2Var, context, c);
            } else {
                yecVar = null;
            }
            kz2 context2 = yy2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    cz5Var = (cz5) context2.get(lj5.c);
                }
            }
            if (cz5Var != null && !cz5Var.isActive()) {
                CancellationException cancellationException = cz5Var.getCancellationException();
                c(cancellationException);
                yy2Var.resumeWith(j4f.a(cancellationException));
            } else if (f != null) {
                yy2Var.resumeWith(new rj9(f));
            } else {
                yy2Var.resumeWith(g(i));
            }
            if (yecVar != null && !yecVar.S()) {
                return;
            }
            wod.a(context, c);
        } catch (Throwable th) {
            h(th);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
