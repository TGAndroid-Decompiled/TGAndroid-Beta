package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vf4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final xf4 e;

    public vf4(xf4 xf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = xf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.hf4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf4.a(hf4, long, long):void");
    }

    public final void b(hf4 hf4Var, int i) {
        int i2;
        Object obj = this.a;
        xf4 xf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = xf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, (byte) 25), 0L);
        ct5 ct5Var = xf4Var.F;
        if (ct5Var != null) {
            ct5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1(ct5Var, str, i2, ct5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof bb7) && i2 == 0) {
            lt3 downloadController = xf4Var.getDownloadController();
            bb7 bb7Var = (bb7) obj;
            downloadController.getClass();
            bm.f3(new ql7(downloadController, bb7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new gt3(downloadController, bb7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(hf4 hf4Var, File file) {
        Object obj = this.a;
        xf4 xf4Var = this.e;
        if (!hf4Var.y && hf4Var.z) {
            xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, (byte) 25), 0L);
            return;
        }
        ig4 F = xf4.F(obj);
        if (F != null) {
            jg4 jg4Var = xf4Var.getFileLoader().d;
            jg4Var.getClass();
            if (file != null) {
                jg4Var.i(new g33(jg4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof bb7) {
            bb7 bb7Var = (bb7) obj;
            if (this.b != null && bb7Var.P) {
                lt3 downloadController = xf4Var.getDownloadController();
                downloadController.getClass();
                if (bb7Var.F0() != null) {
                    bm.f3(new it3(downloadController, bb7Var.F0(), bb7Var, (byte) 1));
                }
            }
        }
        if (!hf4Var.y) {
            xf4Var.x.remove(this.c);
            ct5 ct5Var = xf4Var.F;
            if (ct5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                ct5Var.b.u.remove(str);
                bm.f3(new r62(ct5Var, file, str, ct5Var.a, obj2, b));
            }
        }
        xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, (byte) 25), 0L);
    }
}
