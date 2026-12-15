package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class i8c extends paa {
    public boolean f2;
    public final j8c g2;

    public i8c(j8c j8cVar, j8c j8cVar2, Activity activity) {
        super(j8cVar2, activity, false, null, 3, null);
        this.g2 = j8cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        j8c j8cVar = this.g2;
        i = ((e) j8cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(ilc.h(i).f0)) {
            sy6 mediaDataController = j8cVar.getMediaDataController();
            i2 = ((e) j8cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(ilc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == sy6.r0(document)) {
                z = true;
            }
        }
        j8cVar.h0(l, z);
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
