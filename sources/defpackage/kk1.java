package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class kk1 extends yz3 {
    public final byte g0;

    public kk1(Context context, l4b l4bVar, e eVar, int i, boolean z, f6c f6cVar, byte b) {
        super(context, l4bVar, eVar, i, z, f6cVar);
        this.g0 = b;
    }

    @Override
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cm.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cm.n);
                    return;
                }
                return;
        }
    }
}
