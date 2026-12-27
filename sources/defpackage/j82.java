package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class j82 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j82(xy5 xy5Var, File file, String str, int i, Object obj, int i2) {
        this.d = xy5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        rx1 rx1Var;
        boolean z;
        tk4 G;
        int i;
        byte b2 = this.a;
        vh7 vh7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                rx1 rx1Var2 = (rx1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                if (t42Var.J0 && !t42Var.K0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (t42Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer s02 = PhotoViewer.s0();
                t82 t82Var = chatAttachAlertPhotoLayout.F1;
                if (t42Var.L0) {
                    rx1Var = null;
                } else {
                    rx1Var = rx1Var2;
                }
                s02.p1(list, this.b, b3, false, t82Var, rx1Var);
                PhotoViewer.s0().H1(t42Var.U0);
                if (t42Var.J0 && !t42Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (t42Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer s03 = PhotoViewer.s0();
                    if (t42Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s03.T = z;
                }
                if (t42Var.K0) {
                    PhotoViewer.s0().V(null, null, false, t42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s04 = PhotoViewer.s0();
                    Editable text = t42Var.j0().getText();
                    s04.z7 = true;
                    s04.A7 = text;
                    s04.K1(null, text, false, false);
                    s04.F2(null);
                    return;
                }
                return;
            default:
                xy5 xy5Var = (xy5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                xy5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = hk4.G(obj)) != null)) {
                    if (obj instanceof vh7) {
                        vh7Var = (vh7) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (yg2.V(kq7.w1(i2).O0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (i6h.d(i, G, vh7Var, i2)) {
                        an.e(file.toString());
                    }
                }
                e38.f(i2).k(145, str, file);
                nz5 nz5Var = xy5Var.b;
                nz5Var.s.b(new rz2(nz5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public j82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, rx1 rx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = rx1Var;
    }
}
