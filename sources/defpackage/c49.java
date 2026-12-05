package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class c49 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public c49(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((h49) eVar).c0();
                return;
            default:
                ((f2d) eVar).k0(true);
                return;
        }
    }
}
