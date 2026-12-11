package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bdb extends xe9 {
    public final Activity c;
    public final cdb d;

    public bdb(cdb cdbVar, Activity activity) {
        this.d = cdbVar;
        this.c = activity;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        ct ctVar = (ct) zf9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ctVar.b(stickerSetCovered, z);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ct ctVar = new ct(this.c, false);
        ctVar.setLayoutParams(new lf9(-1, am.M(82.0f)));
        return new zf9(ctVar);
    }
}
