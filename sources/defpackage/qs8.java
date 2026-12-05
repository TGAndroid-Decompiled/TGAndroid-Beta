package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qs8 extends sd9 {
    public final gr8 c;

    public qs8(gr8 gr8Var) {
        this.c = gr8Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final int b() {
        return Integer.MAX_VALUE;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        gr8 gr8Var = this.c;
        ArrayList arrayList = gr8Var.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ss8 ss8Var = (ss8) ue9Var.a;
        ss8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ss8Var.s = true;
        ss8Var.a(!gr8Var.k3, false, false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ss8 ss8Var = new ss8(this.c, viewGroup.getContext());
        ss8Var.setLayoutParams(new ge9(-1, -2));
        return new ue9(ss8Var);
    }
}
