package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class j62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j62(ne neVar, File file, String str, int i, Object obj, int i2) {
        this.d = neVar;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        yv1 yv1Var;
        boolean z;
        ah4 G;
        int i;
        byte b2 = this.a;
        xa7 xa7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                yv1 yv1Var2 = (yv1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                v22 v22Var = chatAttachAlertPhotoLayout.d;
                if (v22Var.J0 && !v22Var.K0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (v22Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer s02 = PhotoViewer.s0();
                t62 t62Var = chatAttachAlertPhotoLayout.F1;
                if (v22Var.L0) {
                    yv1Var = null;
                } else {
                    yv1Var = yv1Var2;
                }
                s02.p1(list, this.b, b3, false, t62Var, yv1Var);
                PhotoViewer.s0().H1(v22Var.U0);
                if (v22Var.J0 && !v22Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (v22Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer s03 = PhotoViewer.s0();
                    if (v22Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s03.T = z;
                }
                if (v22Var.K0) {
                    PhotoViewer.s0().U(null, null, false, v22Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s04 = PhotoViewer.s0();
                    Editable text = v22Var.j0().getText();
                    s04.z7 = true;
                    s04.A7 = text;
                    s04.K1(null, text, false, false);
                    s04.F2(null);
                    return;
                }
                return;
            default:
                ne neVar = (ne) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                neVar.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = og4.G(obj)) != null)) {
                    if (obj instanceof xa7) {
                        xa7Var = (xa7) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (pe2.V(gj7.w1(i2).O0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (ywh.d(i, G, xa7Var, i2)) {
                        nm.e(file.toString());
                    }
                }
                yv7.f(i2).k(145, str, file);
                xt5 xt5Var = (xt5) neVar.c;
                xt5Var.s.b(new xw2(xt5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public j62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, yv1 yv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = yv1Var;
    }
}
