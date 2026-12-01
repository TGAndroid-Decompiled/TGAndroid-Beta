package defpackage;

import android.content.Context;
public final class epf implements tof {
    public final l56 a;
    public final nof b;

    public epf(Context context, nof nofVar) {
        this.b = nofVar;
        c61 c61Var = c61.e;
        kac.b(context);
        iac c = kac.a().c(c61Var);
        if (c61.d.contains(new w44("json"))) {
            new l56(new r8f(c, (byte) 6));
        }
        this.a = new l56(new r8f(c, (byte) 7));
    }

    @Override
    public final void a(px pxVar) {
        z90 z90Var;
        this.b.getClass();
        jac jacVar = (jac) this.a.get();
        if (pxVar.b) {
            z90Var = z90.a(pxVar.k());
        } else {
            z90Var = new z90(null, pxVar.k(), gr8.b, null);
        }
        jacVar.a(z90Var, new qmb((byte) 21));
    }
}
