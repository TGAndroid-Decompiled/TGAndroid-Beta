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
                l10 l10Var = (l10) obj;
                l10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            k10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        l10Var.b(2);
                        l94 l94Var = l10Var.c;
                        if (l94Var != null) {
                            l94Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    l94 l94Var2 = l10Var.c;
                    if (l94Var2 != null) {
                        l94Var2.h.b(33, -1, 0).b();
                    }
                    l10Var.a();
                    l10Var.b(1);
                    return;
                } else if (i != -2 && ((y00Var = l10Var.d) == null || y00Var.a != 1)) {
                    l10Var.b(4);
                    return;
                } else {
                    l94 l94Var3 = l10Var.c;
                    if (l94Var3 != null) {
                        l94Var3.h.b(33, 0, 0).b();
                    }
                    l10Var.b(3);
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
