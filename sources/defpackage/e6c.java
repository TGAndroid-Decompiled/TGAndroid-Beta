package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class e6c extends e9a {
    public boolean f2;
    public final f6c g2;

    public e6c(f6c f6cVar, f6c f6cVar2, Activity activity) {
        super(f6cVar2, activity, false, null, 3, null);
        this.g2 = f6cVar;
        this.f2 = true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        f6c f6cVar = this.g2;
        i = ((e) f6cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(djc.h(i).f0)) {
            rx6 mediaDataController = f6cVar.getMediaDataController();
            i2 = ((e) f6cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(djc.h(i2).f0);
            if (o0 == null) {
                j = 0;
            } else {
                j = o0.set.id;
            }
            if (j == rx6.r0(document)) {
                z = true;
            }
        }
        f6cVar.h0(l, z);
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
