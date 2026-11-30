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

    public g52(vo5 vo5Var, File file, String str, int i, Object obj, int i2) {
        this.d = vo5Var;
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
        jd4 F;
        int i;
        byte b2 = this.a;
        a77 a77Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                cv1 cv1Var2 = (cv1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (s12Var.B1) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                q52 q52Var = chatAttachAlertPhotoLayout.m1;
                if (s12Var.B1) {
                    cv1Var = null;
                } else {
                    cv1Var = cv1Var2;
                }
                r02.o1(list, this.b, b3, false, q52Var, cv1Var);
                PhotoViewer.r0().G1(s12Var.K1);
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.r0().P = false;
                } else if (s12Var.N2 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (s12Var.O2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (s12Var.A1) {
                    PhotoViewer.r0().U(null, null, false, s12Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.U()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = s12Var.V0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                vo5 vo5Var = (vo5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                vo5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = zc4.F(obj)) != null)) {
                    if (obj instanceof a77) {
                        a77Var = (a77) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (gd2.V(ef7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (y2f.d(i, F, a77Var, i2)) {
                        hl.e(file.toString());
                    }
                }
                lq7.f(i2).k(143, str, file);
                lp5 lp5Var = vo5Var.b;
                lp5Var.s.c(new lv2((byte) 1, this.c, file, lp5Var, str));
                return;
        }
    }

    public g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, cv1 cv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = cv1Var;
    }
}
