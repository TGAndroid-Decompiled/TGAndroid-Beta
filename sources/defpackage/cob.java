package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cob extends no9 {
    public final Activity c;
    public final dob d;

    public cob(dob dobVar, Activity activity) {
        this.d = dobVar;
        this.c = activity;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        du duVar = (du) pp9Var.a;
        ArrayList arrayList = this.d.c;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        duVar.b(stickerSetCovered, z);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        du duVar = new du(this.c, false);
        duVar.setLayoutParams(new bp9(-1, an.M(82.0f)));
        return new pp9(duVar);
    }
}
