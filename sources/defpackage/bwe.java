package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class bwe extends qba {
    public boolean i2;
    public final cwe j2;

    public bwe(cwe cweVar, cwe cweVar2, Activity activity) {
        super(cweVar2, activity, false, null, 3, null);
        this.j2 = cweVar;
        this.i2 = true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        long j;
        cwe cweVar = this.j2;
        i = ((e) cweVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(t9f.h(i).i0)) {
            zz6 mediaDataController = cweVar.getMediaDataController();
            i2 = ((e) cweVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(t9f.h(i2).i0);
            if (p0 == null) {
                j = 0;
            } else {
                j = p0.set.id;
            }
            if (j == zz6.s0(document)) {
                z = true;
            }
        }
        cweVar.o0(l, z);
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
