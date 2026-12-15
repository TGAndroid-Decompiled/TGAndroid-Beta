package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qeb extends cg9 {
    public final Activity c;
    public final reb d;

    public qeb(reb rebVar, Activity activity) {
        this.d = rebVar;
        this.c = activity;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        dt dtVar = (dt) eh9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dtVar.b(stickerSetCovered, z);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new qg9(-1, bm.M(82.0f)));
        return new eh9(dtVar);
    }
}
