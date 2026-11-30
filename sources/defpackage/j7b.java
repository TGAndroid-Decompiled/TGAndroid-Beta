package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j7b extends k99 {
    public final Activity c;
    public final k7b d;

    public j7b(k7b k7bVar, Activity activity) {
        this.d = k7bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        es esVar = (es) na9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        esVar.b(stickerSetCovered, z);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        es esVar = new es(this.c, false);
        esVar.setLayoutParams(new z99(-1, gl.M(82.0f)));
        return new na9(esVar);
    }
}
