package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class job extends to9 {
    public final Activity c;
    public final kob d;

    public job(kob kobVar, Activity activity) {
        this.d = kobVar;
        this.c = activity;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        fu fuVar = (fu) vp9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        fuVar.b(stickerSetCovered, z);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        fu fuVar = new fu(this.c, false);
        fuVar.setLayoutParams(new hp9(-1, cn.M(82.0f)));
        return new vp9(fuVar);
    }
}
