package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class c62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public c62(mo5 mo5Var, File file, String str, int i, Object obj, int i2) {
        this.d = mo5Var;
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
        kd4 E;
        int i;
        byte b2 = this.a;
        s67 s67Var = null;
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
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                if (o22Var.z1 && !o22Var.A1) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (o22Var.B1) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                m62 m62Var = chatAttachAlertPhotoLayout.m1;
                if (o22Var.B1) {
                    zv1Var = null;
                } else {
                    zv1Var = zv1Var2;
                }
                r02.o1(list, this.b, b3, false, m62Var, zv1Var);
                PhotoViewer.r0().G1(o22Var.K1);
                if (o22Var.z1 && !o22Var.A1) {
                    PhotoViewer.r0().P = false;
                } else if (o22Var.N2 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (o22Var.O2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (o22Var.A1) {
                    PhotoViewer.r0().U(null, null, false, o22Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.U()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = o22Var.V0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                mo5 mo5Var = (mo5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                mo5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (E = ad4.E(obj)) != null)) {
                    if (obj instanceof s67) {
                        s67Var = (s67) obj;
                    }
                    long j = E.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (de2.V(ye7.t1(i2).N0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (o1f.d(i, E, s67Var, i2)) {
                        hm.e(file.toString());
                    }
                }
                op7.f(i2).k(143, str, file);
                dp5 dp5Var = mo5Var.b;
                dp5Var.s.c(new gw2(dp5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public c62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zv1 zv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zv1Var;
    }
}
