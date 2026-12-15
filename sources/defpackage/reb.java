package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class reb extends dg9 {
    public final Activity c;
    public final seb d;

    public reb(seb sebVar, Activity activity) {
        this.d = sebVar;
        this.c = activity;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        dt dtVar = (dt) fh9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dtVar.b(stickerSetCovered, z);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new rg9(-1, bm.M(82.0f)));
        return new fh9(dtVar);
    }
}
