package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class tj1 extends ay3 {
    public final byte g0;

    public tj1(Context context, uwa uwaVar, e eVar, int i, boolean z, ule uleVar, byte b) {
        super(context, uwaVar, eVar, i, z, uleVar);
        this.g0 = b;
    }

    @Override
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(nm.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(nm.n);
                    return;
                }
                return;
        }
    }
}
