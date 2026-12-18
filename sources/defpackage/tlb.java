package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class tlb implements wvc, xvc {
    public final StickersActivity a;

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (zqcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.y0((ilb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.s0((zqc) obj, (View) obj2);
    }
}
