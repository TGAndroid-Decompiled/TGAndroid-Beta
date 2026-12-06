package defpackage;

import java.util.concurrent.CancellationException;
public abstract class hr3 extends mrb {
    public int c;

    public hr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract bz2 d();

    public Throwable f(Object obj) {
        tr2 tr2Var;
        if (obj instanceof tr2) {
            tr2Var = (tr2) obj;
        } else {
            tr2Var = null;
        }
        if (tr2Var == null) {
            return null;
        }
        return tr2Var.a;
    }

    public final void h(Throwable th) {
        ume.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        ugc ugcVar;
        try {
            bz2 d = d();
            d.getClass();
            fr3 fr3Var = (fr3) d;
            cz2 cz2Var = fr3Var.e;
            Object obj = fr3Var.h;
            oz2 context = cz2Var.getContext();
            Object c = qqd.c(context, obj);
            rz5 rz5Var = null;
            if (c != qqd.a) {
                ugcVar = jme.c(cz2Var, context, c);
            } else {
                ugcVar = null;
            }
            oz2 context2 = cz2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    rz5Var = (rz5) context2.get(zj5.c);
                }
            }
            if (rz5Var != null && !rz5Var.isActive()) {
                CancellationException cancellationException = rz5Var.getCancellationException();
                c(cancellationException);
                cz2Var.resumeWith(i6f.a(cancellationException));
            } else if (f != null) {
                cz2Var.resumeWith(new il9(f));
            } else {
                cz2Var.resumeWith(g(i));
            }
            if (ugcVar != null && !ugcVar.S()) {
                return;
            }
            qqd.a(context, c);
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
