package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class mcb implements elc, flc {
    public final StickersActivity a;

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.l0((sgc) obj, (View) obj2);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (sgcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((bcb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
