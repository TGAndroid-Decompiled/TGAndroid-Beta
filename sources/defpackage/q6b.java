package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class q6b implements efc, ffc {
    public final StickersActivity a;

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (tacVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.p0((f6b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((tac) obj, (View) obj2);
    }
}
