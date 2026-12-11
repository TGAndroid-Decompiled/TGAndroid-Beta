package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ef4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final gf4 e;

    public ef4(gf4 gf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = gf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.qe4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef4.a(qe4, long, long):void");
    }

    public final void b(qe4 qe4Var, int i) {
        int i2;
        Object obj = this.a;
        gf4 gf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = gf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, (byte) 26), 0L);
        es5 es5Var = gf4Var.F;
        if (es5Var != null) {
            es5Var.b.u.remove(str);
            i2 = i;
            am.f3(new kr1(es5Var, str, i2, es5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof ca7) && i2 == 0) {
            us3 downloadController = gf4Var.getDownloadController();
            ca7 ca7Var = (ca7) obj;
            downloadController.getClass();
            am.f3(new pk7(downloadController, ca7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ps3(downloadController, ca7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(qe4 qe4Var, File file) {
        Object obj = this.a;
        gf4 gf4Var = this.e;
        if (!qe4Var.y && qe4Var.z) {
            gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, (byte) 26), 0L);
            return;
        }
        rf4 F = gf4.F(obj);
        if (F != null) {
            sf4 sf4Var = gf4Var.getFileLoader().d;
            sf4Var.getClass();
            if (file != null) {
                sf4Var.i(new d13(sf4Var, file, F, (byte) 27));
            }
        }
        if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            if (this.b != null && ca7Var.P) {
                us3 downloadController = gf4Var.getDownloadController();
                downloadController.getClass();
                if (ca7Var.F0() != null) {
                    am.f3(new rs3(downloadController, ca7Var.F0(), ca7Var, (byte) 1));
                }
            }
        }
        if (!qe4Var.y) {
            gf4Var.x.remove(this.c);
            es5 es5Var = gf4Var.F;
            if (es5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                es5Var.b.u.remove(str);
                am.f3(new r62(es5Var, file, str, es5Var.a, obj2, b));
            }
        }
        gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, (byte) 26), 0L);
    }
}
