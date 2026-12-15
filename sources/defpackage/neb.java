package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class neb extends zf9 {
    public final Activity c;
    public final oeb d;

    public neb(oeb oebVar, Activity activity) {
        this.d = oebVar;
        this.c = activity;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        dt dtVar = (dt) bh9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dtVar.b(stickerSetCovered, z);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new ng9(-1, bm.M(82.0f)));
        return new bh9(dtVar);
    }
}
