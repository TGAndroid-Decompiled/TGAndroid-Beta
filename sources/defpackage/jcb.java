package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jcb extends be9 {
    public final Activity c;
    public final kcb d;

    public jcb(kcb kcbVar, Activity activity) {
        this.d = kcbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        ws wsVar = (ws) ef9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        wsVar.b(stickerSetCovered, z);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ws wsVar = new ws(this.c, false);
        wsVar.setLayoutParams(new qe9(-1, ul.M(82.0f)));
        return new ef9(wsVar);
    }
}
