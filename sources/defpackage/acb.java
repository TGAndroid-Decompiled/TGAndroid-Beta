package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class acb extends sd9 {
    public final Activity c;
    public final bcb d;

    public acb(bcb bcbVar, Activity activity) {
        this.d = bcbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        rs rsVar = (rs) ue9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        rsVar.b(stickerSetCovered, z);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        rs rsVar = new rs(this.c, false);
        rsVar.setLayoutParams(new ge9(-1, pl.M(82.0f)));
        return new ue9(rsVar);
    }
}
