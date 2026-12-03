package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class t29 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public t29(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((y29) eVar).c0();
                return;
            default:
                ((r0d) eVar).k0(true);
                return;
        }
    }
}
