package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class lhc extends xia {
    public boolean i2;
    public final mhc j2;

    public lhc(mhc mhcVar, mhc mhcVar2, Activity activity) {
        super(mhcVar2, activity, false, null, 3, null);
        this.j2 = mhcVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        mhc mhcVar = this.j2;
        i = ((e) mhcVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(yuc.h(i).i0)) {
            i57 mediaDataController = mhcVar.getMediaDataController();
            i2 = ((e) mhcVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(yuc.h(i2).i0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == i57.s0(document)) {
                z = true;
            }
        }
        mhcVar.n0(l, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
