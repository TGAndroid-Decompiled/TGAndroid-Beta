package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class l62 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public l62(pt5 pt5Var, File file, String str, int i, Object obj, int i2) {
        this.d = pt5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        zv1 zv1Var;
        boolean z;
        fg4 G;
        int i;
        byte b2 = this.a;
        fc7 fc7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                zv1 zv1Var2 = (zv1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                if (u22Var.G0 && !u22Var.H0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (u22Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer s02 = PhotoViewer.s0();
                v62 v62Var = chatAttachAlertPhotoLayout.C1;
                if (u22Var.I0) {
                    zv1Var = null;
                } else {
                    zv1Var = zv1Var2;
                }
                s02.p1(list, this.b, b3, false, v62Var, zv1Var);
                PhotoViewer.s0().H1(u22Var.R0);
                if (u22Var.G0 && !u22Var.H0) {
                    PhotoViewer.s0().P = false;
                } else if (u22Var.Z1 != 0) {
                    PhotoViewer.s0().P = true;
                    PhotoViewer s03 = PhotoViewer.s0();
                    if (u22Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s03.Q = z;
                }
                if (u22Var.H0) {
                    PhotoViewer.s0().V(null, null, false, u22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer s04 = PhotoViewer.s0();
                    Editable text = u22Var.i0().getText();
                    s04.w7 = true;
                    s04.x7 = text;
                    s04.K1(null, text, false, false);
                    s04.F2(null);
                    return;
                }
                return;
            default:
                pt5 pt5Var = (pt5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                pt5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = uf4.G(obj)) != null)) {
                    if (obj instanceof fc7) {
                        fc7Var = (fc7) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (bf2.V(pk7.u1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (zcf.d(i, G, fc7Var, i2)) {
                        bm.e(file.toString());
                    }
                }
                xw7.f(i2).k(145, str, file);
                fu5 fu5Var = pt5Var.b;
                fu5Var.s.b(new px2(fu5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zv1 zv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zv1Var;
    }
}
