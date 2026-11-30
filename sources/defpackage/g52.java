package defpackage;

import android.text.Editable;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class g52 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Serializable f;
    public final Object h;

    public g52(rn5 rn5Var, File file, String str, int i, Object obj, int i2) {
        this.d = rn5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        cv1 cv1Var;
        boolean z;
        dd4 F;
        int i;
        byte b2 = this.a;
        y57 y57Var = null;
        Object obj = this.h;
        Serializable serializable = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) serializable;
                cv1 cv1Var2 = (cv1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.t1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (s12Var.B1) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer q02 = PhotoViewer.q0();
                r52 r52Var = chatAttachAlertPhotoLayout.i1;
                if (s12Var.B1) {
                    cv1Var = null;
                } else {
                    cv1Var = cv1Var2;
                }
                q02.o1(arrayList, this.b, b3, false, r52Var, cv1Var);
                PhotoViewer.q0().G1(s12Var.K1);
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.q0().P = false;
                } else if (s12Var.N2 != 0) {
                    PhotoViewer.q0().P = true;
                    PhotoViewer q03 = PhotoViewer.q0();
                    if (s12Var.O2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q03.Q = z;
                }
                if (s12Var.A1) {
                    PhotoViewer.q0().U(null, null, false, s12Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.T()) {
                    PhotoViewer q04 = PhotoViewer.q0();
                    Editable text = s12Var.V0().getText();
                    q04.u7 = true;
                    q04.v7 = text;
                    q04.J1(null, text, false, false);
                    q04.E2(null);
                    return;
                }
                return;
            default:
                rn5 rn5Var = (rn5) obj3;
                File file = (File) obj2;
                String str = (String) serializable;
                rn5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = tc4.F(obj)) != null)) {
                    if (obj instanceof y57) {
                        y57Var = (y57) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (fd2.V(ce7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (c1f.d(i, F, y57Var, i2)) {
                        gl.e(file.toString());
                    }
                }
                ep7.f(i2).k(143, str, file);
                ho5 ho5Var = rn5Var.b;
                ho5Var.s.c(new jv2((byte) 1, this.c, file, ho5Var, str));
                return;
        }
    }

    public g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, ArrayList arrayList, int i2, cv1 cv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = arrayList;
        this.b = i2;
        this.h = cv1Var;
    }
}
