package defpackage;

import java.util.concurrent.CancellationException;
public abstract class uv3 extends y2c {
    public int c;

    public uv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract v13 d();

    public Throwable f(Object obj) {
        pu2 pu2Var;
        if (obj instanceof pu2) {
            pu2Var = (pu2) obj;
        } else {
            pu2Var = null;
        }
        if (pu2Var == null) {
            return null;
        }
        return pu2Var.a;
    }

    public final void h(Throwable th) {
        m2f.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        vsc vscVar;
        try {
            v13 d = d();
            d.getClass();
            sv3 sv3Var = (sv3) d;
            w13 w13Var = sv3Var.e;
            Object obj = sv3Var.h;
            i23 context = w13Var.getContext();
            Object c = y4e.c(context, obj);
            e86 e86Var = null;
            if (c != y4e.a) {
                vscVar = w1f.c(w13Var, context, c);
            } else {
                vscVar = null;
            }
            i23 context2 = w13Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    e86Var = (e86) context2.get(zt7.b);
                }
            }
            if (e86Var != null && !e86Var.isActive()) {
                CancellationException cancellationException = e86Var.getCancellationException();
                c(cancellationException);
                w13Var.resumeWith(blf.a(cancellationException));
            } else if (f != null) {
                w13Var.resumeWith(new tu9(f));
            } else {
                w13Var.resumeWith(g(i));
            }
            if (vscVar != null && !vscVar.S()) {
                return;
            }
            y4e.a(context, c);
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
