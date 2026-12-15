package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class qj1 extends jx3 {
    public final byte d0;

    public qj1(Context context, jwa jwaVar, e eVar, int i, boolean z, rxb rxbVar, byte b) {
        super(context, jwaVar, eVar, i, z, rxbVar);
        this.d0 = b;
    }

    @Override
    public final void g() {
        switch (this.d0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(bm.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(bm.n);
                    return;
                }
                return;
        }
    }
}
