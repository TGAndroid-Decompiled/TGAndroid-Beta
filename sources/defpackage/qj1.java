package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class qj1 extends lx3 {
    public final byte d0;

    public qj1(Context context, mwa mwaVar, e eVar, int i, boolean z, yxb yxbVar, byte b) {
        super(context, mwaVar, eVar, i, z, yxbVar);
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
