package defpackage;

import java.util.concurrent.CancellationException;
public abstract class jr3 extends dsb {
    public int c;

    public jr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract dz2 d();

    public Throwable f(Object obj) {
        xr2 xr2Var;
        if (obj instanceof xr2) {
            xr2Var = (xr2) obj;
        } else {
            xr2Var = null;
        }
        if (xr2Var == null) {
            return null;
        }
        return xr2Var.a;
    }

    public final void h(Throwable th) {
        fne.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        dhc dhcVar;
        try {
            dz2 d = d();
            d.getClass();
            hr3 hr3Var = (hr3) d;
            ez2 ez2Var = hr3Var.e;
            Object obj = hr3Var.h;
            qz2 context = ez2Var.getContext();
            Object c = crd.c(context, obj);
            t06 t06Var = null;
            if (c != crd.a) {
                dhcVar = ume.c(ez2Var, context, c);
            } else {
                dhcVar = null;
            }
            qz2 context2 = ez2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    t06Var = (t06) context2.get(cl5.c);
                }
            }
            if (t06Var != null && !t06Var.isActive()) {
                CancellationException cancellationException = t06Var.getCancellationException();
                c(cancellationException);
                ez2Var.resumeWith(w6f.a(cancellationException));
            } else if (f != null) {
                ez2Var.resumeWith(new ul9(f));
            } else {
                ez2Var.resumeWith(g(i));
            }
            if (dhcVar != null && !dhcVar.S()) {
                return;
            }
            crd.a(context, c);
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
