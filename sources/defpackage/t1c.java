package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class t1c extends f5a {
    public boolean f2;
    public final u1c g2;

    public t1c(u1c u1cVar, u1c u1cVar2, Activity activity) {
        super(u1cVar2, activity, false, null, 3, null);
        this.g2 = u1cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        u1c u1cVar = this.g2;
        i = ((e) u1cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(wec.h(i).f0)) {
            qu6 mediaDataController = u1cVar.getMediaDataController();
            i2 = ((e) u1cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(wec.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == qu6.r0(document)) {
                z = true;
            }
        }
        u1cVar.f0(l, z);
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
