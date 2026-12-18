package defpackage;

import android.content.Context;
import android.view.View;
public final class o8b extends ksc {
    public final t8b T;

    public o8b(t8b t8bVar, bn9 bn9Var, Context context, int i, zx8 zx8Var, f6c f6cVar) {
        super(bn9Var, context, i, 0, true, zx8Var, f6cVar);
        this.T = t8bVar;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        super.t(co9Var, i);
        View view = co9Var.a;
        if (!(view instanceof r8b)) {
            return;
        }
        r8b r8bVar = (r8b) view;
        p8b p8bVar = r8bVar.w;
        boolean V0 = this.T.V0(p8bVar);
        r8bVar.c.g(V0, false);
        r8bVar.r.a(V0, false);
        r8bVar.setOnClickListener(new g59(this, p8bVar, (byte) 19));
    }
}
