package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class d10 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public d10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        t00 t00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g10 g10Var = (g10) obj;
                g10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            f10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        g10Var.b(2);
                        h94 h94Var = g10Var.c;
                        if (h94Var != null) {
                            h94Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    h94 h94Var2 = g10Var.c;
                    if (h94Var2 != null) {
                        h94Var2.h.b(33, -1, 0).b();
                    }
                    g10Var.a();
                    g10Var.b(1);
                    return;
                } else if (i != -2 && ((t00Var = g10Var.d) == null || t00Var.a != 1)) {
                    g10Var.b(4);
                    return;
                } else {
                    h94 h94Var3 = g10Var.c;
                    if (h94Var3 != null) {
                        h94Var3.h.b(33, 0, 0).b();
                    }
                    g10Var.b(3);
                    return;
                }
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i != 1) {
                    mediaController.W = false;
                    return;
                }
                return;
        }
    }
}
