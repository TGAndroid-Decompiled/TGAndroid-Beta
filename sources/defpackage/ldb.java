package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ldb extends k01 {
    public ArrayList U1;
    public LimitPreviewView V1;

    public final void U0(long j) {
        ArrayList arrayList = this.U1;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.V1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) y50.g(1, arrayList));
        }
    }
}
