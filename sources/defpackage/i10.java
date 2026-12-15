package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class i10 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public i10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        y00 y00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k10 k10Var = (k10) obj;
                k10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            zs8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        k10Var.b(2);
                        y94 y94Var = k10Var.c;
                        if (y94Var != null) {
                            y94Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    y94 y94Var2 = k10Var.c;
                    if (y94Var2 != null) {
                        y94Var2.h.b(33, -1, 0).b();
                    }
                    k10Var.a();
                    k10Var.b(1);
                    return;
                } else if (i != -2 && ((y00Var = k10Var.d) == null || y00Var.a != 1)) {
                    k10Var.b(4);
                    return;
                } else {
                    y94 y94Var3 = k10Var.c;
                    if (y94Var3 != null) {
                        y94Var3.h.b(33, 0, 0).b();
                    }
                    k10Var.b(3);
                    return;
                }
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (i != 1) {
                    mediaController.W = false;
                    return;
                }
                return;
        }
    }
}
