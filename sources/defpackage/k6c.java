package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class k6c extends m9a {
    public boolean f2;
    public final l6c g2;

    public k6c(l6c l6cVar, l6c l6cVar2, Activity activity) {
        super(l6cVar2, activity, false, null, 3, null);
        this.g2 = l6cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        l6c l6cVar = this.g2;
        i = ((e) l6cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(njc.h(i).f0)) {
            dy6 mediaDataController = l6cVar.getMediaDataController();
            i2 = ((e) l6cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(njc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == dy6.r0(document)) {
                z = true;
            }
        }
        l6cVar.g0(l, z);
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
