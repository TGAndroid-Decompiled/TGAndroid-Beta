package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r9b extends pb9 {
    public final Activity c;
    public final s9b d;

    public r9b(s9b s9bVar, Activity activity) {
        this.d = s9bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        ds dsVar = (ds) vc9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dsVar.b(stickerSetCovered, z);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        ds dsVar = new ds(this.c, false);
        dsVar.setLayoutParams(new hc9(-1, gl.M(82.0f)));
        return new vc9(dsVar);
    }
}
