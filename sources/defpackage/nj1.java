package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class nj1 extends nx3 {
    public final byte d0;

    public nj1(Context context, oya oyaVar, e eVar, int i, boolean z, k0c k0cVar, byte b) {
        super(context, oyaVar, eVar, i, z, k0cVar);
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
