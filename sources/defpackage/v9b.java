package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v9b extends tb9 {
    public final Activity c;
    public final w9b d;

    public v9b(w9b w9bVar, Activity activity) {
        this.d = w9bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        ds dsVar = (ds) zc9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dsVar.b(stickerSetCovered, z);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        ds dsVar = new ds(this.c, false);
        dsVar.setLayoutParams(new lc9(-1, gl.M(82.0f)));
        return new zc9(dsVar);
    }
}
