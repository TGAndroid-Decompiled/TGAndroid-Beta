package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class u62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public u62(fs5 fs5Var, File file, String str, int i, Object obj, int i2) {
        this.d = fs5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        kw1 kw1Var;
        boolean z;
        sf4 F;
        int i;
        byte b2 = this.a;
        pa7 pa7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                kw1 kw1Var2 = (kw1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                if (f32Var.G0 && !f32Var.H0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (f32Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                e72 e72Var = chatAttachAlertPhotoLayout.w1;
                if (f32Var.I0) {
                    kw1Var = null;
                } else {
                    kw1Var = kw1Var2;
                }
                r02.o1(list, this.b, b3, false, e72Var, kw1Var);
                PhotoViewer.r0().G1(f32Var.R0);
                if (f32Var.G0 && !f32Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (f32Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (f32Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (f32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, f32Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = f32Var.j0().getText();
                    r04.w7 = true;
                    r04.x7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                fs5 fs5Var = (fs5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                fs5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = hf4.F(obj)) != null)) {
                    if (obj instanceof pa7) {
                        pa7Var = (pa7) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (we2.V(xi7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (t7f.d(i, F, pa7Var, i2)) {
                        bm.e(file.toString());
                    }
                }
                dv7.f(i2).k(145, str, file);
                vs5 vs5Var = fs5Var.b;
                vs5Var.s.b(new hx2(vs5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, kw1 kw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = kw1Var;
    }
}
