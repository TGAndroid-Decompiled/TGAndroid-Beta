package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class v3c extends y6a {
    public boolean f2;
    public final w3c g2;

    public v3c(w3c w3cVar, w3c w3cVar2, Activity activity) {
        super(w3cVar2, activity, false, null, 3, null);
        this.g2 = w3cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        w3c w3cVar = this.g2;
        i = ((e) w3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ygc.h(i).f0)) {
            hw6 mediaDataController = w3cVar.getMediaDataController();
            i2 = ((e) w3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ygc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == hw6.r0(document)) {
                z = true;
            }
        }
        w3cVar.g0(l, z);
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
