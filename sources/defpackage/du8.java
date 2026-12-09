package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class du8 extends gf9 {
    public final ss8 c;

    public du8(ss8 ss8Var) {
        this.c = ss8Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ss8 ss8Var = this.c;
        ArrayList arrayList = ss8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        fu8 fu8Var = (fu8) ig9Var.a;
        fu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        fu8Var.s = true;
        fu8Var.a(!ss8Var.l3, false, false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        fu8 fu8Var = new fu8(this.c, viewGroup.getContext());
        fu8Var.setLayoutParams(new uf9(-1, -2));
        return new ig9(fu8Var);
    }
}
