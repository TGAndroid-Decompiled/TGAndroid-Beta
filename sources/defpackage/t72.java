package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class t72 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public t72(zx5 zx5Var, File file, String str, int i, Object obj, int i2) {
        this.d = zx5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        zw1 zw1Var;
        boolean z;
        wj4 F;
        int i;
        byte b2 = this.a;
        ug7 ug7Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                zw1 zw1Var2 = (zw1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                if (d42Var.J0 && !d42Var.K0) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (d42Var.L0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer q02 = PhotoViewer.q0();
                d82 d82Var = chatAttachAlertPhotoLayout.F1;
                if (d42Var.L0) {
                    zw1Var = null;
                } else {
                    zw1Var = zw1Var2;
                }
                q02.o1(list, this.b, b3, false, d82Var, zw1Var);
                PhotoViewer.q0().G1(d42Var.U0);
                if (d42Var.J0 && !d42Var.K0) {
                    PhotoViewer.q0().S = false;
                } else if (d42Var.c2 != 0) {
                    PhotoViewer.q0().S = true;
                    PhotoViewer q03 = PhotoViewer.q0();
                    if (d42Var.d2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q03.T = z;
                }
                if (d42Var.K0) {
                    PhotoViewer.q0().U(null, null, false, d42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer q04 = PhotoViewer.q0();
                    Editable text = d42Var.i0().getText();
                    q04.z7 = true;
                    q04.A7 = text;
                    q04.J1(null, text, false, false);
                    q04.E2(null);
                    return;
                }
                return;
            default:
                zx5 zx5Var = (zx5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                zx5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = kj4.F(obj)) != null)) {
                    if (obj instanceof ug7) {
                        ug7Var = (ug7) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (dg2.V(ep7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (kkf.d(i, F, ug7Var, i2)) {
                        cm.e(file.toString());
                    }
                }
                v18.f(i2).k(145, str, file);
                py5 py5Var = zx5Var.b;
                py5Var.s.b(new wy2(py5Var, str, this.c, file, (byte) 1));
                return;
        }
    }

    public t72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zw1 zw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zw1Var;
    }
}
