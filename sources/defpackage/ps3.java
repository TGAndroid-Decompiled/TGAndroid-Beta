package defpackage;

import java.util.concurrent.CancellationException;
public abstract class ps3 extends wee {
    public int c;

    public ps3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract uy2 d();

    public Throwable f(Object obj) {
        ur2 ur2Var;
        if (obj instanceof ur2) {
            ur2Var = (ur2) obj;
        } else {
            ur2Var = null;
        }
        if (ur2Var == null) {
            return null;
        }
        return ur2Var.a;
    }

    public final void h(Throwable th) {
        veh.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        a4f a4fVar;
        try {
            uy2 d = d();
            d.getClass();
            ns3 ns3Var = (ns3) d;
            vy2 vy2Var = ns3Var.e;
            Object obj = ns3Var.h;
            hz2 context = vy2Var.getContext();
            Object c = wfg.c(context, obj);
            h26 h26Var = null;
            if (c != wfg.a) {
                a4fVar = xdh.c(vy2Var, context, c);
            } else {
                a4fVar = null;
            }
            hz2 context2 = vy2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    h26Var = (h26) context2.get(gn7.b);
                }
            }
            if (h26Var != null && !h26Var.isActive()) {
                CancellationException cancellationException = h26Var.getCancellationException();
                c(cancellationException);
                vy2Var.resumeWith(gwh.a(cancellationException));
            } else if (f != null) {
                vy2Var.resumeWith(new im9(f));
            } else {
                vy2Var.resumeWith(g(i));
            }
            if (a4fVar != null && !a4fVar.S()) {
                return;
            }
            wfg.a(context, c);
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
