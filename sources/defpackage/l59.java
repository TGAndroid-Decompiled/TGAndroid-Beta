package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class l59 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public l59(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((p59) eVar).d0();
                return;
            default:
                ((x2d) eVar).l0(true);
                return;
        }
    }
}
