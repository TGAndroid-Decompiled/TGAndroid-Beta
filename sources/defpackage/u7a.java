package defpackage;

import android.view.WindowManager;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class u7a implements Runnable {
    public final byte a;
    public final SecretMediaViewer b;

    public u7a(SecretMediaViewer secretMediaViewer, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }

    @Override
    public final void run() {
        Locale locale;
        String format;
        String format2;
        byte b = this.a;
        SecretMediaViewer secretMediaViewer = this.b;
        switch (b) {
            case 0:
                secretMediaViewer.M0 = null;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.e.setLayerType(0, null);
                secretMediaViewer.e.setVisibility(4);
                secretMediaViewer.s = false;
                secretMediaViewer.P = null;
                secretMediaViewer.O = false;
                secretMediaViewer.j();
                nm.i3(new u7a(secretMediaViewer, (byte) 4), 50L);
                return;
            case 1:
                p8a p8aVar = secretMediaViewer.e;
                if (p8aVar != null) {
                    p8aVar.setLayerType(0, null);
                    secretMediaViewer.e.setVisibility(4);
                    secretMediaViewer.o0 = (byte) 0;
                    secretMediaViewer.s = false;
                    secretMediaViewer.P = null;
                    secretMediaViewer.O = false;
                    secretMediaViewer.j();
                    nm.i3(new u7a(secretMediaViewer, (byte) 4), 50L);
                    secretMediaViewer.e.setScaleX(1.0f);
                    secretMediaViewer.e.setScaleY(1.0f);
                    return;
                }
                return;
            case 2:
                cm8 cm8Var = secretMediaViewer.H;
                if (cm8Var != null) {
                    long S = cm8Var.S();
                    long U = secretMediaViewer.H.U();
                    if (U == -9223372036854775807L) {
                        S = 0;
                        U = 0;
                    }
                    if (U > 0) {
                        igf igfVar = secretMediaViewer.S;
                        if (!igfVar.f) {
                            igfVar.h(false, ((float) S) / ((float) U));
                            secretMediaViewer.T.invalidate();
                        }
                    }
                    int[] iArr = secretMediaViewer.l1;
                    Arrays.fill(iArr, 0);
                    int[] iArr2 = secretMediaViewer.m1;
                    Arrays.fill(iArr2, 0);
                    cm8 cm8Var2 = secretMediaViewer.H;
                    if (cm8Var2 != null) {
                        long max = Math.max(0L, cm8Var2.S()) / 1000;
                        long max2 = Math.max(0L, secretMediaViewer.H.U()) / 1000;
                        iArr[0] = (int) (max / 60);
                        iArr[1] = (int) (max % 60);
                        iArr2[0] = (int) (max2 / 60);
                        iArr2[1] = (int) (max2 % 60);
                    }
                    int i = iArr[0];
                    if (i >= 60) {
                        locale = Locale.ROOT;
                        format = String.format(locale, "%02d:%02d:%02d", Integer.valueOf(i / 60), Integer.valueOf(iArr[0] % 60), Integer.valueOf(iArr[1]));
                    } else {
                        locale = Locale.ROOT;
                        format = String.format(locale, "%02d:%02d", Integer.valueOf(i), Integer.valueOf(iArr[1]));
                    }
                    int i2 = iArr2[0];
                    if (i2 >= 60) {
                        format2 = String.format(locale, "%02d:%02d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(iArr2[0] % 60), Integer.valueOf(iArr2[1]));
                    } else {
                        format2 = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(iArr2[1]));
                    }
                    secretMediaViewer.U.l(format + " / " + format2, false);
                    if (secretMediaViewer.H.c0()) {
                        nm.i3(secretMediaViewer.k1, 17L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                secretMediaViewer.n(false, true);
                return;
            default:
                cu5 cu5Var = secretMediaViewer.k0;
                if (cu5Var != null) {
                    cu5Var.a();
                    secretMediaViewer.k0 = null;
                }
                secretMediaViewer.h.e0(null);
                try {
                    if (secretMediaViewer.d.getParent() != null) {
                        ((WindowManager) secretMediaViewer.b.getSystemService("window")).removeView(secretMediaViewer.d);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                secretMediaViewer.l0 = false;
                return;
        }
    }

    public u7a(SecretMediaViewer secretMediaViewer, gn8 gn8Var, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }
}
