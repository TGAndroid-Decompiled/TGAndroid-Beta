package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class s69 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public s69(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((w69) eVar).d0();
                return;
            default:
                ((f5d) eVar).l0(true);
                return;
        }
    }
}
