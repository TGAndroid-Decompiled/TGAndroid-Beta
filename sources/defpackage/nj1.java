package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class nj1 extends vw3 {
    public final byte d0;

    public nj1(Context context, bva bvaVar, e eVar, int i, boolean z, ewb ewbVar, byte b) {
        super(context, bvaVar, eVar, i, z, ewbVar);
        this.d0 = b;
    }

    @Override
    public final void g() {
        switch (this.d0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(am.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(am.n);
                    return;
                }
                return;
        }
    }
}
