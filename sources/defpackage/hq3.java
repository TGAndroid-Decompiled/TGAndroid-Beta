package defpackage;

import java.util.concurrent.CancellationException;
public abstract class hq3 extends yob {
    public int c;

    public hq3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract dy2 d();

    public Throwable f(Object obj) {
        br2 br2Var;
        if (obj instanceof br2) {
            br2Var = (br2) obj;
        } else {
            br2Var = null;
        }
        if (br2Var == null) {
            return null;
        }
        return br2Var.a;
    }

    public final void h(Throwable th) {
        ake.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        bec becVar;
        try {
            dy2 d = d();
            d.getClass();
            fq3 fq3Var = (fq3) d;
            ey2 ey2Var = fq3Var.e;
            Object obj = fq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = wnd.c(context, obj);
            hy5 hy5Var = null;
            if (c != wnd.a) {
                becVar = pje.c(ey2Var, context, c);
            } else {
                becVar = null;
            }
            qy2 context2 = ey2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    hy5Var = (hy5) context2.get(qi5.c);
                }
            }
            if (hy5Var != null && !hy5Var.isActive()) {
                CancellationException cancellationException = hy5Var.getCancellationException();
                c(cancellationException);
                ey2Var.resumeWith(l3f.a(cancellationException));
            } else if (f != null) {
                ey2Var.resumeWith(new bj9(f));
            } else {
                ey2Var.resumeWith(g(i));
            }
            if (becVar != null && !becVar.S()) {
                return;
            }
            wnd.a(context, c);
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
