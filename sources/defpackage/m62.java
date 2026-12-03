package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class m62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m62(nq5 nq5Var, File file, String str, int i, Object obj, int i2) {
        this.d = nq5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        cw1 cw1Var;
        boolean z;
        bf4 F;
        int i;
        byte b2 = this.a;
        u87 u87Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                cw1 cw1Var2 = (cw1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                if (x22Var.G0 && !x22Var.H0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (x22Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                w62 w62Var = chatAttachAlertPhotoLayout.w1;
                if (x22Var.I0) {
                    cw1Var = null;
                } else {
                    cw1Var = cw1Var2;
                }
                r02.o1(list, this.b, b3, false, w62Var, cw1Var);
                PhotoViewer.r0().G1(x22Var.R0);
                if (x22Var.G0 && !x22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (x22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (x22Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (x22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, x22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = x22Var.j0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                nq5 nq5Var = (nq5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                nq5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = qe4.F(obj)) != null)) {
                    if (obj instanceof u87) {
                        u87Var = (u87) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (oe2.V(ah7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (z4f.d(i, F, u87Var, i2)) {
                        pl.e(file.toString());
                    }
                }
                es7.f(i2).k(143, str, file);
                dr5 dr5Var = nq5Var.b;
                dr5Var.s.b(new yw2(dr5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public m62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, cw1 cw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = cw1Var;
    }
}
