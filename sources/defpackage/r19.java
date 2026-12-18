package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r19 extends an9 {
    public final g09 c;

    public r19(g09 g09Var) {
        this.c = g09Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        g09 g09Var = this.c;
        ArrayList arrayList = g09Var.j3;
        if (arrayList.isEmpty()) {
            return;
        }
        t19 t19Var = (t19) co9Var.a;
        t19Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        t19Var.s = true;
        t19Var.a(!g09Var.o3, false, false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        t19 t19Var = new t19(this.c, viewGroup.getContext());
        t19Var.setLayoutParams(new on9(-1, -2));
        return new co9(t19Var);
    }
}
