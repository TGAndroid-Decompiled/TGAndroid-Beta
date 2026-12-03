package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u3c extends x6a {
    public boolean f2;
    public final v3c g2;

    public u3c(v3c v3cVar, v3c v3cVar2, Activity activity) {
        super(v3cVar2, activity, false, null, 3, null);
        this.g2 = v3cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        v3c v3cVar = this.g2;
        i = ((e) v3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(xgc.h(i).f0)) {
            gw6 mediaDataController = v3cVar.getMediaDataController();
            i2 = ((e) v3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(xgc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == gw6.r0(document)) {
                z = true;
            }
        }
        v3cVar.g0(l, z);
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
