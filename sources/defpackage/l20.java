package defpackage;

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class l20 implements AudioManager.OnAudioFocusChangeListener {
    public final byte a;
    public final Object b;

    public l20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAudioFocusChange(int i) {
        c20 c20Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n20 n20Var = (n20) obj;
                n20Var.getClass();
                if (i != -3 && i != -2) {
                    if (i != -1) {
                        if (i != 1) {
                            g19.q(i, "Unknown focus change type: ", "AudioFocusManager");
                            return;
                        }
                        n20Var.b(2);
                        de4 de4Var = n20Var.c;
                        if (de4Var != null) {
                            de4Var.h.b(33, 1, 0).b();
                            return;
                        }
                        return;
                    }
                    de4 de4Var2 = n20Var.c;
                    if (de4Var2 != null) {
                        de4Var2.h.b(33, -1, 0).b();
                    }
                    n20Var.a();
                    n20Var.b(1);
                    return;
                } else if (i != -2 && ((c20Var = n20Var.d) == null || c20Var.a != 1)) {
                    n20Var.b(4);
                    return;
                } else {
                    de4 de4Var3 = n20Var.c;
                    if (de4Var3 != null) {
                        de4Var3.h.b(33, 0, 0).b();
                    }
                    n20Var.b(3);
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
