package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mmb extends an9 {
    public final Activity c;
    public final nmb d;

    public mmb(nmb nmbVar, Activity activity) {
        this.d = nmbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        et etVar = (et) co9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        etVar.b(stickerSetCovered, z);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        et etVar = new et(this.c, false);
        etVar.setLayoutParams(new on9(-1, cm.M(82.0f)));
        return new co9(etVar);
    }
}
