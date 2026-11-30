package defpackage;

import java.util.concurrent.CancellationException;
public abstract class np3 extends snb {
    public int c;

    public np3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract kx2 d();

    public Throwable f(Object obj) {
        iq2 iq2Var;
        if (obj instanceof iq2) {
            iq2Var = (iq2) obj;
        } else {
            iq2Var = null;
        }
        if (iq2Var == null) {
            return null;
        }
        return iq2Var.a;
    }

    public final void h(Throwable th) {
        tie.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        wcc wccVar;
        try {
            kx2 d = d();
            d.getClass();
            lp3 lp3Var = (lp3) d;
            lx2 lx2Var = lp3Var.e;
            Object obj = lp3Var.h;
            xx2 context = lx2Var.getContext();
            Object c = smd.c(context, obj);
            ix5 ix5Var = null;
            if (c != smd.a) {
                wccVar = iie.c(lx2Var, context, c);
            } else {
                wccVar = null;
            }
            xx2 context2 = lx2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    ix5Var = (ix5) context2.get(sh5.c);
                }
            }
            if (ix5Var != null && !ix5Var.isActive()) {
                CancellationException cancellationException = ix5Var.getCancellationException();
                c(cancellationException);
                lx2Var.resumeWith(e2f.a(cancellationException));
            } else if (f != null) {
                lx2Var.resumeWith(new xh9(f));
            } else {
                lx2Var.resumeWith(g(i));
            }
            if (wccVar != null && !wccVar.S()) {
                return;
            }
            smd.a(context, c);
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
