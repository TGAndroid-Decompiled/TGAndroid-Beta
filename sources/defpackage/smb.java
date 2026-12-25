package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class smb implements axc, bxc {
    public final StickersActivity a;

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (yrcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((hmb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.s0((yrc) obj, (View) obj2);
    }
}
