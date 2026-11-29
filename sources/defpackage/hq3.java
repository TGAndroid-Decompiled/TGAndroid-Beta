package defpackage;

import java.util.concurrent.CancellationException;
public abstract class hq3 extends wmb {
    public int c;

    public hq3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract fy2 d();

    public Throwable f(Object obj) {
        er2 er2Var;
        if (obj instanceof er2) {
            er2Var = (er2) obj;
        } else {
            er2Var = null;
        }
        if (er2Var == null) {
            return null;
        }
        return er2Var.a;
    }

    public final void h(Throwable th) {
        hhe.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        acc accVar;
        try {
            fy2 d = d();
            d.getClass();
            fq3 fq3Var = (fq3) d;
            gy2 gy2Var = fq3Var.e;
            Object obj = fq3Var.h;
            sy2 context = gy2Var.getContext();
            Object c = lld.c(context, obj);
            ax5 ax5Var = null;
            if (c != lld.a) {
                accVar = wge.c(gy2Var, context, c);
            } else {
                accVar = null;
            }
            sy2 context2 = gy2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    ax5Var = (ax5) context2.get(jh5.c);
                }
            }
            if (ax5Var != null && !ax5Var.isActive()) {
                CancellationException cancellationException = ax5Var.getCancellationException();
                c(cancellationException);
                gy2Var.resumeWith(w0f.a(cancellationException));
            } else if (f != null) {
                gy2Var.resumeWith(new ah9(f));
            } else {
                gy2Var.resumeWith(g(i));
            }
            if (accVar != null && !accVar.S()) {
                return;
            }
            lld.a(context, c);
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
