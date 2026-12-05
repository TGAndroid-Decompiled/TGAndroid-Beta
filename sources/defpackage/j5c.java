package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class j5c extends g8a {
    public boolean f2;
    public final k5c g2;

    public j5c(k5c k5cVar, k5c k5cVar2, Activity activity) {
        super(k5cVar2, activity, false, null, 3, null);
        this.g2 = k5cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        k5c k5cVar = this.g2;
        i = ((e) k5cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(nic.h(i).f0)) {
            sw6 mediaDataController = k5cVar.getMediaDataController();
            i2 = ((e) k5cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(nic.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == sw6.r0(document)) {
                z = true;
            }
        }
        k5cVar.g0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
