package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a39 extends no9 {
    public final q19 c;

    public a39(q19 q19Var) {
        this.c = q19Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        q19 q19Var = this.c;
        ArrayList arrayList = q19Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        c39 c39Var = (c39) pp9Var.a;
        c39Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        c39Var.s = true;
        c39Var.a(!q19Var.n3, false, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        c39 c39Var = new c39(this.c, viewGroup.getContext());
        c39Var.setLayoutParams(new bp9(-1, -2));
        return new pp9(c39Var);
    }
}
