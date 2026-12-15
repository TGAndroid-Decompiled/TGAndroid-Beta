package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class p69 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public p69(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((t69) eVar).d0();
                return;
            default:
                ((b5d) eVar).l0(true);
                return;
        }
    }
}
