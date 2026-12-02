package defpackage;

import java.util.concurrent.CancellationException;
public abstract class br3 extends spb {
    public int c;

    public br3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract wy2 d();

    public Throwable f(Object obj) {
        or2 or2Var;
        if (obj instanceof or2) {
            or2Var = (or2) obj;
        } else {
            or2Var = null;
        }
        if (or2Var == null) {
            return null;
        }
        return or2Var.a;
    }

    public final void h(Throwable th) {
        ale.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        yec yecVar;
        try {
            wy2 d = d();
            d.getClass();
            zq3 zq3Var = (zq3) d;
            xy2 xy2Var = zq3Var.e;
            Object obj = zq3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = xod.c(context, obj);
            bz5 bz5Var = null;
            if (c != xod.a) {
                yecVar = pke.c(xy2Var, context, c);
            } else {
                yecVar = null;
            }
            jz2 context2 = xy2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    bz5Var = (bz5) context2.get(kj5.c);
                }
            }
            if (bz5Var != null && !bz5Var.isActive()) {
                CancellationException cancellationException = bz5Var.getCancellationException();
                c(cancellationException);
                xy2Var.resumeWith(k4f.a(cancellationException));
            } else if (f != null) {
                xy2Var.resumeWith(new rj9(f));
            } else {
                xy2Var.resumeWith(g(i));
            }
            if (yecVar != null && !yecVar.S()) {
                return;
            }
            xod.a(context, c);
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
