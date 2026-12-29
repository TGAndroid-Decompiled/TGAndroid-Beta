package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class vdb implements sbf, tbf {
    public final StickersActivity a;

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (v6fVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((kdb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.t0((v6f) obj, (View) obj2);
    }
}
