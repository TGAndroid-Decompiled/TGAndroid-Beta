package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ff4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final hf4 e;

    public ff4(hf4 hf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = hf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.re4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff4.a(re4, long, long):void");
    }

    public final void b(re4 re4Var, int i) {
        int i2;
        Object obj = this.a;
        hf4 hf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = hf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, (byte) 27), 0L);
        fs5 fs5Var = hf4Var.F;
        if (fs5Var != null) {
            fs5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new mr1(fs5Var, str, i2, fs5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof pa7) && i2 == 0) {
            ws3 downloadController = hf4Var.getDownloadController();
            pa7 pa7Var = (pa7) obj;
            downloadController.getClass();
            bm.f3(new cl7(downloadController, pa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new rs3(downloadController, pa7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(re4 re4Var, File file) {
        Object obj = this.a;
        hf4 hf4Var = this.e;
        if (!re4Var.y && re4Var.z) {
            hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, (byte) 27), 0L);
            return;
        }
        sf4 F = hf4.F(obj);
        if (F != null) {
            tf4 tf4Var = hf4Var.getFileLoader().d;
            tf4Var.getClass();
            if (file != null) {
                tf4Var.i(new nx2(tf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            if (this.b != null && pa7Var.P) {
                ws3 downloadController = hf4Var.getDownloadController();
                downloadController.getClass();
                if (pa7Var.F0() != null) {
                    bm.f3(new ts3(downloadController, pa7Var.F0(), pa7Var, (byte) 1));
                }
            }
        }
        if (!re4Var.y) {
            hf4Var.x.remove(this.c);
            fs5 fs5Var = hf4Var.F;
            if (fs5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                fs5Var.b.u.remove(str);
                bm.f3(new u62(fs5Var, file, str, fs5Var.a, obj2, b));
            }
        }
        hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, (byte) 27), 0L);
    }
}
