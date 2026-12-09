package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class v59 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public v59(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((z59) eVar).c0();
                return;
            default:
                ((i3d) eVar).k0(true);
                return;
        }
    }
}
