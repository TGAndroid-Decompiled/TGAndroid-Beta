package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class sj1 extends zx3 {
    public final byte g0;

    public sj1(Context context, zua zuaVar, e eVar, int i, boolean z, wie wieVar, byte b) {
        super(context, zuaVar, eVar, i, z, wieVar);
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
