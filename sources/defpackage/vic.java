package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class vic extends xja {
    public boolean i2;
    public final wic j2;

    public vic(wic wicVar, wic wicVar2, Activity activity) {
        super(wicVar2, activity, false, null, 3, null);
        this.j2 = wicVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        wic wicVar = this.j2;
        i = ((e) wicVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(hwc.h(i).i0)) {
            x57 mediaDataController = wicVar.getMediaDataController();
            i2 = ((e) wicVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(hwc.h(i2).i0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == x57.s0(document)) {
                z = true;
            }
        }
        wicVar.n0(l, z);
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
