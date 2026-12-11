package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tt8 extends xe9 {
    public final is8 c;

    public tt8(is8 is8Var) {
        this.c = is8Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        is8 is8Var = this.c;
        ArrayList arrayList = is8Var.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        vt8 vt8Var = (vt8) zf9Var.a;
        vt8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        vt8Var.s = true;
        vt8Var.a(!is8Var.l3, false, false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        vt8 vt8Var = new vt8(this.c, viewGroup.getContext());
        vt8Var.setLayoutParams(new lf9(-1, -2));
        return new zf9(vt8Var);
    }
}
