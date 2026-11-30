package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q8b extends qa9 {
    public final Activity c;
    public final r8b d;

    public q8b(r8b r8bVar, Activity activity) {
        this.d = r8bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        es esVar = (es) ub9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        esVar.b(stickerSetCovered, z);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        es esVar = new es(this.c, false);
        esVar.setLayoutParams(new gb9(-1, hl.M(82.0f)));
        return new ub9(esVar);
    }
}
