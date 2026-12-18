package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class n10 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public n10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        e10 e10Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p10 p10Var = (p10) obj;
                p10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            wz8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        p10Var.b(2);
                        fd4 fd4Var = p10Var.c;
                        if (fd4Var != null) {
                            fd4Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    fd4 fd4Var2 = p10Var.c;
                    if (fd4Var2 != null) {
                        fd4Var2.h.b(33, -1, 0).b();
                    }
                    p10Var.a();
                    p10Var.b(1);
                    return;
                } else if (i != -2 && ((e10Var = p10Var.d) == null || e10Var.a != 1)) {
                    p10Var.b(4);
                    return;
                } else {
                    fd4 fd4Var3 = p10Var.c;
                    if (fd4Var3 != null) {
                        fd4Var3.h.b(33, 0, 0).b();
                    }
                    p10Var.b(3);
                    return;
                }
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (i != 1) {
                    mediaController.Z = false;
                    return;
                }
                return;
        }
    }
}
