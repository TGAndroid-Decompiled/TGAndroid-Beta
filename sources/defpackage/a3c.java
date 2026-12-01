package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class a3c extends h6a {
    public boolean f2;
    public final b3c g2;

    public a3c(b3c b3cVar, b3c b3cVar2, Activity activity) {
        super(b3cVar2, activity, false, null, 3, null);
        this.g2 = b3cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        b3c b3cVar = this.g2;
        i = ((e) b3cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(bgc.h(i).f0)) {
            ov6 mediaDataController = b3cVar.getMediaDataController();
            i2 = ((e) b3cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(bgc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == ov6.r0(document)) {
                z = true;
            }
        }
        b3cVar.f0(l, z);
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
