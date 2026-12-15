package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g8c extends naa {
    public boolean f2;
    public final h8c g2;

    public g8c(h8c h8cVar, h8c h8cVar2, Activity activity) {
        super(h8cVar2, activity, false, null, 3, null);
        this.g2 = h8cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        h8c h8cVar = this.g2;
        i = ((e) h8cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(glc.h(i).f0)) {
            qy6 mediaDataController = h8cVar.getMediaDataController();
            i2 = ((e) h8cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(glc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == qy6.r0(document)) {
                z = true;
            }
        }
        h8cVar.h0(l, z);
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
