package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gdb extends gf9 {
    public final Activity c;
    public final hdb d;

    public gdb(hdb hdbVar, Activity activity) {
        this.d = hdbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ct ctVar = (ct) ig9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ctVar.b(stickerSetCovered, z);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        ct ctVar = new ct(this.c, false);
        ctVar.setLayoutParams(new uf9(-1, bm.M(82.0f)));
        return new ig9(ctVar);
    }
}
