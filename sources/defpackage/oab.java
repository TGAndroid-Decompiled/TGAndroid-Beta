package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oab extends lc9 {
    public final Activity c;
    public final pab d;

    public oab(pab pabVar, Activity activity) {
        this.d = pabVar;
        this.c = activity;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        rs rsVar = (rs) pd9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        rsVar.b(stickerSetCovered, z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        rs rsVar = new rs(this.c, false);
        rsVar.setLayoutParams(new bd9(-1, pl.M(82.0f)));
        return new pd9(rsVar);
    }
}
