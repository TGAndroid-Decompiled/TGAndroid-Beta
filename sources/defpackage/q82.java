package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class q82 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public q82(gz5 gz5Var, File file, String str, int i, Object obj, int i2) {
        this.d = gz5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        yx1 yx1Var;
        boolean z;
        al4 G;
        int i;
        byte b2 = this.a;
        fi7 fi7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                yx1 yx1Var2 = (yx1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                a52 a52Var = chatAttachAlertPhotoLayout.d;
                if (a52Var.J0 && !a52Var.K0) {
                    PhotoViewer.r0().U1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (a52Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                a92 a92Var = chatAttachAlertPhotoLayout.F1;
                if (a52Var.L0) {
                    yx1Var = null;
                } else {
                    yx1Var = yx1Var2;
                }
                r02.p1(list, this.b, b3, false, a92Var, yx1Var);
                PhotoViewer.r0().H1(a52Var.U0);
                if (a52Var.J0 && !a52Var.K0) {
                    PhotoViewer.r0().S = false;
                } else if (a52Var.c2 != 0) {
                    PhotoViewer.r0().S = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (a52Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.T = z;
                }
                if (a52Var.K0) {
                    PhotoViewer.r0().V(null, null, false, a52Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = a52Var.i0().getText();
                    r04.z7 = true;
                    r04.A7 = text;
                    r04.K1(null, text, false, false);
                    r04.F2(null);
                    return;
                }
                return;
            default:
                gz5 gz5Var = (gz5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                gz5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = ok4.G(obj)) != null)) {
                    if (obj instanceof fi7) {
                        fi7Var = (fi7) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (hh2.V(pq7.v1(i2).N0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (xmf.d(i, G, fi7Var, i2)) {
                        cn.e(file.toString());
                    }
                }
                j38.f(i2).k(145, str, file);
                wz5 wz5Var = gz5Var.b;
                wz5Var.s.b(new zz2(wz5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public q82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, yx1 yx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = yx1Var;
    }
}
