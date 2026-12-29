package defpackage;

import java.util.concurrent.CancellationException;
public abstract class qs3 extends she {
    public int c;

    public qs3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract wy2 d();

    public Throwable f(Object obj) {
        vr2 vr2Var;
        if (obj instanceof vr2) {
            vr2Var = (vr2) obj;
        } else {
            vr2Var = null;
        }
        if (vr2Var == null) {
            return null;
        }
        return vr2Var.a;
    }

    public final void h(Throwable th) {
        iih.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        r7f r7fVar;
        try {
            wy2 d = d();
            d.getClass();
            os3 os3Var = (os3) d;
            xy2 xy2Var = os3Var.e;
            Object obj = os3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = ojg.c(context, obj);
            i26 i26Var = null;
            if (c != ojg.a) {
                r7fVar = qhh.c(xy2Var, context, c);
            } else {
                r7fVar = null;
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
                    i26Var = (i26) context2.get(lo7.b);
                }
            }
            if (i26Var != null && !i26Var.isActive()) {
                CancellationException cancellationException = i26Var.getCancellationException();
                c(cancellationException);
                xy2Var.resumeWith(wzh.a(cancellationException));
            } else if (f != null) {
                xy2Var.resumeWith(new bo9(f));
            } else {
                xy2Var.resumeWith(g(i));
            }
            if (r7fVar != null && !r7fVar.S()) {
                return;
            }
            ojg.a(context, c);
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
