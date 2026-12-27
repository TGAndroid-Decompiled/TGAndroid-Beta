package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class dl1 extends b14 {
    public final byte g0;

    public dl1(Context context, b6b b6bVar, e eVar, int i, boolean z, krd krdVar, byte b) {
        super(context, b6bVar, eVar, i, z, krdVar);
        this.g0 = b;
    }

    @Override
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(an.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(an.n);
                    return;
                }
                return;
        }
    }
}
