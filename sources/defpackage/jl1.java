package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class jl1 extends g14 {
    public final byte g0;

    public jl1(Context context, i6b i6bVar, e eVar, int i, boolean z, h8c h8cVar, byte b) {
        super(context, i6bVar, eVar, i, z, h8cVar);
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
