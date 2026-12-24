package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e39 extends to9 {
    public final t19 c;

    public e39(t19 t19Var) {
        this.c = t19Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        t19 t19Var = this.c;
        ArrayList arrayList = t19Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        g39 g39Var = (g39) vp9Var.a;
        g39Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        g39Var.s = true;
        g39Var.a(!t19Var.n3, false, false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        g39 g39Var = new g39(this.c, viewGroup.getContext());
        g39Var.setLayoutParams(new hp9(-1, -2));
        return new vp9(g39Var);
    }
}
