package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class g52 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public g52(pe peVar, File file, String str, int i, Object obj, int i2) {
        this.d = peVar;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        wu1 wu1Var;
        boolean z;
        xe4 G;
        int i;
        byte b2 = this.a;
        z77 z77Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                wu1 wu1Var2 = (wu1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = chatAttachAlertPhotoLayout.d;
                if (s12Var.J0 && !s12Var.K0) {
                    PhotoViewer.q0().U1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (s12Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer q02 = PhotoViewer.q0();
                q52 q52Var = chatAttachAlertPhotoLayout.F1;
                if (s12Var.L0) {
                    wu1Var = null;
                } else {
                    wu1Var = wu1Var2;
                }
                q02.p1(list, this.b, b3, false, q52Var, wu1Var);
                PhotoViewer.q0().H1(s12Var.U0);
                if (s12Var.J0 && !s12Var.K0) {
                    PhotoViewer.q0().S = false;
                } else if (s12Var.c2 != 0) {
                    PhotoViewer.q0().S = true;
                    PhotoViewer q03 = PhotoViewer.q0();
                    if (s12Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q03.T = z;
                }
                if (s12Var.K0) {
                    PhotoViewer.q0().U(null, null, false, s12Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer q04 = PhotoViewer.q0();
                    Editable text = s12Var.i0().getText();
                    q04.D7 = true;
                    q04.E7 = text;
                    q04.K1(null, text, false, false);
                    q04.F2(null);
                    return;
                }
                return;
            default:
                pe peVar = (pe) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                peVar.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = le4.G(obj)) != null)) {
                    if (obj instanceof z77) {
                        z77Var = (z77) obj;
                    }
                    long j = G.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (gd2.V(gg7.w1(i2).O0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (r8i.d(i, G, z77Var, i2)) {
                        pm.e(file.toString());
                    }
                }
                ws7.f(i2).k(145, str, file);
                sq5 sq5Var = (sq5) peVar.c;
                sq5Var.s.b(new jv2(sq5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, wu1 wu1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = wu1Var;
    }
}
