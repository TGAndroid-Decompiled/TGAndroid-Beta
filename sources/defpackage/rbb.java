package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class rbb implements kkc, lkc {
    public final StickersActivity a;

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (yfcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((gbb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.l0((yfc) obj, (View) obj2);
    }
}
