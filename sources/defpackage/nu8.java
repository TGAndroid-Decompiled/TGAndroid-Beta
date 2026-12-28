package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nu8 extends jf9 {
    public final ft8 c;

    public nu8(ft8 ft8Var) {
        this.c = ft8Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        ft8 ft8Var = this.c;
        ArrayList arrayList = ft8Var.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        pu8 pu8Var = (pu8) kg9Var.a;
        pu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        pu8Var.s = true;
        pu8Var.a(!ft8Var.n3, false, false);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        pu8 pu8Var = new pu8(this.c, viewGroup.getContext());
        pu8Var.setLayoutParams(new wf9(-1, -2));
        return new kg9(pu8Var);
    }
}
