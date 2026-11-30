package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class qz8 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public qz8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((vz8) eVar).a0();
                return;
            default:
                ((hxc) eVar).i0(true);
                return;
        }
    }
}
