package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e29 extends tn9 {
    public final u09 c;

    public e29(u09 u09Var) {
        this.c = u09Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        u09 u09Var = this.c;
        ArrayList arrayList = u09Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        g29 g29Var = (g29) vo9Var.a;
        g29Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        g29Var.s = true;
        g29Var.a(!u09Var.n3, false, false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        g29 g29Var = new g29(this.c, viewGroup.getContext());
        g29Var.setLayoutParams(new ho9(-1, -2));
        return new vo9(g29Var);
    }
}
