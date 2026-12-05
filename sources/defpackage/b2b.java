package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class b2b extends oy0 {
    public ArrayList R1;
    public LimitPreviewView S1;

    public final void T0(long j) {
        ArrayList arrayList = this.R1;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.S1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) a10.g(1, arrayList));
        }
    }
}
