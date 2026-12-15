package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class teb extends fg9 {
    public final Activity c;
    public final ueb d;

    public teb(ueb uebVar, Activity activity) {
        this.d = uebVar;
        this.c = activity;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        dt dtVar = (dt) hh9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dtVar.b(stickerSetCovered, z);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new tg9(-1, bm.M(82.0f)));
        return new hh9(dtVar);
    }
}
