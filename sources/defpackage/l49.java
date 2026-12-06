package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class l49 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public l49(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((q49) eVar).c0();
                return;
            default:
                ((m2d) eVar).k0(true);
                return;
        }
    }
}
