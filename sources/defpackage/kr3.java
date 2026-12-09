package defpackage;

import java.util.concurrent.CancellationException;
public abstract class kr3 extends hsb {
    public int c;

    public kr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract gz2 d();

    public Throwable f(Object obj) {
        yr2 yr2Var;
        if (obj instanceof yr2) {
            yr2Var = (yr2) obj;
        } else {
            yr2Var = null;
        }
        if (yr2Var == null) {
            return null;
        }
        return yr2Var.a;
    }

    public final void h(Throwable th) {
        nne.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        ohc ohcVar;
        try {
            gz2 d = d();
            d.getClass();
            ir3 ir3Var = (ir3) d;
            hz2 hz2Var = ir3Var.e;
            Object obj = ir3Var.h;
            tz2 context = hz2Var.getContext();
            Object c = jrd.c(context, obj);
            v06 v06Var = null;
            if (c != jrd.a) {
                ohcVar = cne.c(hz2Var, context, c);
            } else {
                ohcVar = null;
            }
            tz2 context2 = hz2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    v06Var = (v06) context2.get(dl5.c);
                }
            }
            if (v06Var != null && !v06Var.isActive()) {
                CancellationException cancellationException = v06Var.getCancellationException();
                c(cancellationException);
                hz2Var.resumeWith(f7f.a(cancellationException));
            } else if (f != null) {
                hz2Var.resumeWith(new cm9(f));
            } else {
                hz2Var.resumeWith(g(i));
            }
            if (ohcVar != null && !ohcVar.S()) {
                return;
            }
            jrd.a(context, c);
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
