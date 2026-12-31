package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class cj1 extends jw3 {
    public final byte g0;

    public cj1(Context context, cqa cqaVar, e eVar, int i, boolean z, wue wueVar, byte b) {
        super(context, cqaVar, eVar, i, z, wueVar);
        this.g0 = b;
    }

    @Override
    public final void g() {
        switch (this.g0) {
            case 0:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(pm.n);
                    return;
                }
                return;
            default:
                super.g();
                if (getEmojiView() != null) {
                    getEmojiView().setBottomInset(pm.n);
                    return;
                }
                return;
        }
    }
}
