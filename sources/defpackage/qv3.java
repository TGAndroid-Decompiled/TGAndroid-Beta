package defpackage;

import java.util.concurrent.CancellationException;
public abstract class qv3 extends jnd {
    public int c;

    public qv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract p13 d();

    public Throwable f(Object obj) {
        ju2 ju2Var;
        if (obj instanceof ju2) {
            ju2Var = (ju2) obj;
        } else {
            ju2Var = null;
        }
        if (ju2Var == null) {
            return null;
        }
        return ju2Var.a;
    }

    public final void h(Throwable th) {
        bng.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        ide ideVar;
        try {
            p13 d = d();
            d.getClass();
            ov3 ov3Var = (ov3) d;
            q13 q13Var = ov3Var.e;
            Object obj = ov3Var.h;
            c23 context = q13Var.getContext();
            Object c = opf.c(context, obj);
            z76 z76Var = null;
            if (c != opf.a) {
                ideVar = lmg.c(q13Var, context, c);
            } else {
                ideVar = null;
            }
            c23 context2 = q13Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    z76Var = (z76) context2.get(ju7.b);
                }
            }
            if (z76Var != null && !z76Var.isActive()) {
                CancellationException cancellationException = z76Var.getCancellationException();
                c(cancellationException);
                q13Var.resumeWith(q5h.a(cancellationException));
            } else if (f != null) {
                q13Var.resumeWith(new ov9(f));
            } else {
                q13Var.resumeWith(g(i));
            }
            if (ideVar != null && !ideVar.S()) {
                return;
            }
            opf.a(context, c);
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
