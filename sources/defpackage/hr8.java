package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hr8 extends lc9 {
    public final xp8 c;

    public hr8(xp8 xp8Var) {
        this.c = xp8Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        xp8 xp8Var = this.c;
        ArrayList arrayList = xp8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        jr8 jr8Var = (jr8) pd9Var.a;
        jr8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        jr8Var.s = true;
        jr8Var.a(!xp8Var.k3, false, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        jr8 jr8Var = new jr8(this.c, viewGroup.getContext());
        jr8Var.setLayoutParams(new bd9(-1, -2));
        return new pd9(jr8Var);
    }
}
