package defpackage;

import java.util.concurrent.CancellationException;
public abstract class as3 extends cub {
    public int c;

    public as3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract qz2 d();

    public Throwable f(Object obj) {
        js2 js2Var;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var == null) {
            return null;
        }
        return js2Var.a;
    }

    public final void h(Throwable th) {
        upe.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        hjc hjcVar;
        try {
            qz2 d = d();
            d.getClass();
            yr3 yr3Var = (yr3) d;
            rz2 rz2Var = yr3Var.e;
            Object obj = yr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = itd.c(context, obj);
            u16 u16Var = null;
            if (c != itd.a) {
                hjcVar = hpe.c(rz2Var, context, c);
            } else {
                hjcVar = null;
            }
            d03 context2 = rz2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    u16Var = (u16) context2.get(cm5.c);
                }
            }
            if (u16Var != null && !u16Var.isActive()) {
                CancellationException cancellationException = u16Var.getCancellationException();
                c(cancellationException);
                rz2Var.resumeWith(e9f.a(cancellationException));
            } else if (f != null) {
                rz2Var.resumeWith(new dn9(f));
            } else {
                rz2Var.resumeWith(g(i));
            }
            if (hjcVar != null && !hjcVar.S()) {
                return;
            }
            itd.a(context, c);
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
