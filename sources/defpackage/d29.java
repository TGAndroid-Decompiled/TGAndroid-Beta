package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class d29 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public d29(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((i29) eVar).c0();
                return;
            default:
                ((xzc) eVar).k0(true);
                return;
        }
    }
}
