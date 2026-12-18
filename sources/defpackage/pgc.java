package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class pgc extends iia {
    public boolean i2;
    public final qgc j2;

    public pgc(qgc qgcVar, qgc qgcVar2, Activity activity) {
        super(qgcVar2, activity, false, null, 3, null);
        this.j2 = qgcVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        qgc qgcVar = this.j2;
        i = ((e) qgcVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ztc.h(i).i0)) {
            l47 mediaDataController = qgcVar.getMediaDataController();
            i2 = ((e) qgcVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ztc.h(i2).i0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == l47.r0(document)) {
                z = true;
            }
        }
        qgcVar.n0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
