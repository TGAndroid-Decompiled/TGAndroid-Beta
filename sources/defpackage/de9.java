package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class de9 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public de9(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((he9) eVar).j0();
                return;
            default:
                ((tgd) eVar).r0(true);
                return;
        }
    }
}
