package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class m0c extends y3a {
    public boolean f2;
    public final n0c g2;

    public m0c(n0c n0cVar, n0c n0cVar2, Activity activity) {
        super(n0cVar2, activity, false, null, 3, null);
        this.g2 = n0cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        n0c n0cVar = this.g2;
        i = ((e) n0cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(pdc.h(i).f0)) {
            ot6 mediaDataController = n0cVar.getMediaDataController();
            i2 = ((e) n0cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(pdc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == ot6.r0(document)) {
                z = true;
            }
        }
        n0cVar.e0(l, z);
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
