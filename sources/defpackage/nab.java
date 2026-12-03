package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nab extends kc9 {
    public final Activity c;
    public final oab d;

    public nab(oab oabVar, Activity activity) {
        this.d = oabVar;
        this.c = activity;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        qs qsVar = (qs) od9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        qsVar.b(stickerSetCovered, z);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        qs qsVar = new qs(this.c, false);
        qsVar.setLayoutParams(new ad9(-1, ol.M(82.0f)));
        return new od9(qsVar);
    }
}
