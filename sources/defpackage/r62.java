package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class r62 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public r62(es5 es5Var, File file, String str, int i, Object obj, int i2) {
        this.d = es5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        hw1 hw1Var;
        boolean z;
        rf4 F;
        int i;
        byte b2 = this.a;
        ca7 ca7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                hw1 hw1Var2 = (hw1) obj;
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
                b72 b72Var = chatAttachAlertPhotoLayout.w1;
                if (b32Var.I0) {
                    hw1Var = null;
                } else {
                    hw1Var = hw1Var2;
                }
                r02.o1(list, this.b, b3, false, b72Var, hw1Var);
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
                    r04.w7 = true;
                    r04.x7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                es5 es5Var = (es5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                es5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = gf4.F(obj)) != null)) {
                    if (obj instanceof ca7) {
                        ca7Var = (ca7) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (ve2.V(li7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (k7f.d(i, F, ca7Var, i2)) {
                        am.e(file.toString());
                    }
                }
                ru7.f(i2).k(145, str, file);
                us5 us5Var = es5Var.b;
                us5Var.s.b(new fx2(us5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, hw1 hw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = hw1Var;
    }
}
