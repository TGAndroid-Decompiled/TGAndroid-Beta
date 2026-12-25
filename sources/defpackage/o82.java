package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class o82 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public o82(cz5 cz5Var, File file, String str, int i, Object obj, int i2) {
        this.d = cz5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        wx1 wx1Var;
        boolean z;
        yk4 G;
        int i;
        byte b2 = this.a;
        qh7 qh7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                wx1 wx1Var2 = (wx1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                if (y42Var.J0 && !y42Var.K0) {
                    PhotoViewer.r0().U1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (y42Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                y82 y82Var = chatAttachAlertPhotoLayout.F1;
                if (y42Var.L0) {
                    wx1Var = null;
                } else {
                    wx1Var = wx1Var2;
                }
                r02.p1(list, this.b, b3, false, y82Var, wx1Var);
                PhotoViewer.r0().H1(y42Var.U0);
                if (y42Var.J0 && !y42Var.K0) {
                    PhotoViewer.r0().S = false;
                } else if (y42Var.c2 != 0) {
                    PhotoViewer.r0().S = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (y42Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.T = z;
                }
                if (y42Var.K0) {
                    PhotoViewer.r0().V(null, null, false, y42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = y42Var.i0().getText();
                    r04.z7 = true;
                    r04.A7 = text;
                    r04.K1(null, text, false, false);
                    r04.F2(null);
                    return;
                }
                return;
            default:
                cz5 cz5Var = (cz5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                cz5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = mk4.G(obj)) != null)) {
                    if (obj instanceof qh7) {
                        qh7Var = (qh7) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (fh2.V(cq7.w1(i2).O0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (plf.d(i, G, qh7Var, i2)) {
                        cn.e(file.toString());
                    }
                }
                v28.f(i2).k(145, str, file);
                sz5 sz5Var = cz5Var.b;
                sz5Var.s.b(new xz2(sz5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public o82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, wx1 wx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = wx1Var;
    }
}
