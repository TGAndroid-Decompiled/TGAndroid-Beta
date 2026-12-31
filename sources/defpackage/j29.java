package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class j29 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public j29(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((n29) eVar).j0();
                return;
            default:
                ((m3g) eVar).r0(true);
                return;
        }
    }
}
