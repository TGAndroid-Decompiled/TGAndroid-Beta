package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class kd9 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public kd9(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((od9) eVar).j0();
                return;
            default:
                ((nfd) eVar).r0(true);
                return;
        }
    }
}
