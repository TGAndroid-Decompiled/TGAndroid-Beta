package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class knb extends tn9 {
    public final Activity c;
    public final lnb d;

    public knb(lnb lnbVar, Activity activity) {
        this.d = lnbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        fu fuVar = (fu) vo9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        fuVar.b(stickerSetCovered, z);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        fu fuVar = new fu(this.c, false);
        fuVar.setLayoutParams(new ho9(-1, cn.M(82.0f)));
        return new vo9(fuVar);
    }
}
