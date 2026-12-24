package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ogb extends ai9 {
    public final Activity c;
    public final pgb d;

    public ogb(pgb pgbVar, Activity activity) {
        this.d = pgbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        dt dtVar = (dt) cj9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dtVar.b(stickerSetCovered, z);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new oi9(-1, bm.M(82.0f)));
        return new cj9(dtVar);
    }
}
