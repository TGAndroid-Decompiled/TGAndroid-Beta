package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class icb implements vkc, wkc {
    public final StickersActivity a;

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (ggcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.s0((xbb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.m0((ggc) obj, (View) obj2);
    }
}
