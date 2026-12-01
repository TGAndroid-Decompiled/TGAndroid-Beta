package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u9b extends sb9 {
    public final Activity c;
    public final v9b d;

    public u9b(v9b v9bVar, Activity activity) {
        this.d = v9bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        ds dsVar = (ds) yc9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dsVar.b(stickerSetCovered, z);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ds dsVar = new ds(this.c, false);
        dsVar.setLayoutParams(new kc9(-1, gl.M(82.0f)));
        return new yc9(dsVar);
    }
}
