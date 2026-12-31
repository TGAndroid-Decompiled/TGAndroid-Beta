package defpackage;

import java.util.concurrent.CancellationException;
public abstract class ar3 extends vqe {
    public int c;

    public ar3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract hx2 d();

    public Throwable f(Object obj) {
        fq2 fq2Var;
        if (obj instanceof fq2) {
            fq2Var = (fq2) obj;
        } else {
            fq2Var = null;
        }
        if (fq2Var == null) {
            return null;
        }
        return fq2Var.a;
    }

    public final void h(Throwable th) {
        wqh.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        wff wffVar;
        try {
            hx2 d = d();
            d.getClass();
            yq3 yq3Var = (yq3) d;
            ix2 ix2Var = yq3Var.e;
            Object obj = yq3Var.h;
            ux2 context = ix2Var.getContext();
            Object c = hrg.c(context, obj);
            xy5 xy5Var = null;
            if (c != hrg.a) {
                wffVar = sqh.c(ix2Var, context, c);
            } else {
                wffVar = null;
            }
            ux2 context2 = ix2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    xy5Var = (xy5) context2.get(fk7.c);
                }
            }
            if (xy5Var != null && !xy5Var.isActive()) {
                CancellationException cancellationException = xy5Var.getCancellationException();
                c(cancellationException);
                ix2Var.resumeWith(x7i.a(cancellationException));
            } else if (f != null) {
                ix2Var.resumeWith(new oi9(f));
            } else {
                ix2Var.resumeWith(g(i));
            }
            if (wffVar != null && !wffVar.S()) {
                return;
            }
            hrg.a(context, c);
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
