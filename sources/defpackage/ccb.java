package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class ccb implements b8f, c8f {
    public final StickersActivity a;

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (d3fVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((rbb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.t0((d3f) obj, (View) obj2);
    }
}
