package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class hl1 extends e14 {
    public final byte g0;

    public hl1(Context context, j5b j5bVar, e eVar, int i, boolean z, z6c z6cVar, byte b) {
        super(context, j5bVar, eVar, i, z, z6cVar);
        this.g0 = b;
    }

    @Override
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cn.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(cn.n);
                    return;
                }
                return;
        }
    }
}
