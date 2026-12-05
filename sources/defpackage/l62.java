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

    public l62(uq5 uq5Var, File file, String str, int i, Object obj, int i2) {
        this.d = uq5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        bw1 bw1Var;
        boolean z;
        kf4 F;
        int i;
        byte b2 = this.a;
        e97 e97Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                bw1 bw1Var2 = (bw1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                if (w22Var.G0 && !w22Var.H0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (w22Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                v62 v62Var = chatAttachAlertPhotoLayout.w1;
                if (w22Var.I0) {
                    bw1Var = null;
                } else {
                    bw1Var = bw1Var2;
                }
                r02.o1(list, this.b, b3, false, v62Var, bw1Var);
                PhotoViewer.r0().G1(w22Var.R0);
                if (w22Var.G0 && !w22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (w22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (w22Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (w22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, w22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = w22Var.j0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                uq5 uq5Var = (uq5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                uq5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = ze4.F(obj)) != null)) {
                    if (obj instanceof e97) {
                        e97Var = (e97) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (ne2.V(kh7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (u6f.d(i, F, e97Var, i2)) {
                        pl.e(file.toString());
                    }
                }
                rt7.f(i2).k(145, str, file);
                kr5 kr5Var = uq5Var.b;
                kr5Var.s.b(new xw2(kr5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, bw1 bw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = bw1Var;
    }
}
