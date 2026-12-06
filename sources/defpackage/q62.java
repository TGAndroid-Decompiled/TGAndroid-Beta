package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class q62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public q62(br5 br5Var, File file, String str, int i, Object obj, int i2) {
        this.d = br5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        gw1 gw1Var;
        boolean z;
        of4 F;
        int i;
        byte b2 = this.a;
        k97 k97Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                gw1 gw1Var2 = (gw1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (b32Var.G0 && !b32Var.H0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (b32Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                a72 a72Var = chatAttachAlertPhotoLayout.w1;
                if (b32Var.I0) {
                    gw1Var = null;
                } else {
                    gw1Var = gw1Var2;
                }
                r02.o1(list, this.b, b3, false, a72Var, gw1Var);
                PhotoViewer.r0().G1(b32Var.R0);
                if (b32Var.G0 && !b32Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (b32Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (b32Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (b32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, b32Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = b32Var.j0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                br5 br5Var = (br5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                br5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = df4.F(obj)) != null)) {
                    if (obj instanceof k97) {
                        k97Var = (k97) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (se2.V(qh7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (y6f.d(i, F, k97Var, i2)) {
                        ul.e(file.toString());
                    }
                }
                yt7.f(i2).k(145, str, file);
                rr5 rr5Var = br5Var.b;
                rr5Var.s.b(new cx2(rr5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, gw1 gw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = gw1Var;
    }
}
