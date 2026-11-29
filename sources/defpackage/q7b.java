package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q7b extends t99 {
    public final Activity c;
    public final r7b d;

    public q7b(r7b r7bVar, Activity activity) {
        this.d = r7bVar;
        this.c = activity;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        et etVar = (et) xa9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        etVar.b(stickerSetCovered, z);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        et etVar = new et(this.c, false);
        etVar.setLayoutParams(new ja9(-1, hm.L(82.0f)));
        return new xa9(etVar);
    }
}
