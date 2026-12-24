package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class mk4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final ok4 e;

    public mk4(ok4 ok4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ok4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.yj4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk4.a(yj4, long, long):void");
    }

    public final void b(yj4 yj4Var, int i) {
        int i2;
        Object obj = this.a;
        ok4 ok4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ok4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, (byte) 27), 0L);
        gz5 gz5Var = ok4Var.I;
        if (gz5Var != null) {
            gz5Var.b.u.remove(str);
            i2 = i;
            cn.g3(new at1(gz5Var, str, i2, gz5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof fi7) && i2 == 0) {
            ix3 downloadController = ok4Var.getDownloadController();
            fi7 fi7Var = (fi7) obj;
            downloadController.getClass();
            cn.g3(new us7(downloadController, fi7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new dx3(downloadController, fi7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(yj4 yj4Var, File file) {
        Object obj = this.a;
        ok4 ok4Var = this.e;
        if (!yj4Var.z && yj4Var.A) {
            ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, (byte) 27), 0L);
            return;
        }
        al4 G = ok4.G(obj);
        if (G != null) {
            bl4 bl4Var = ok4Var.getFileLoader().d;
            bl4Var.getClass();
            if (file != null) {
                bl4Var.i(new x33(bl4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            if (this.b != null && fi7Var.P) {
                ix3 downloadController = ok4Var.getDownloadController();
                downloadController.getClass();
                if (fi7Var.I0() != null) {
                    cn.g3(new fx3(downloadController, fi7Var.I0(), fi7Var, (byte) 1));
                }
            }
        }
        if (!yj4Var.z) {
            ok4Var.x.remove(this.c);
            gz5 gz5Var = ok4Var.I;
            if (gz5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                gz5Var.b.u.remove(str);
                cn.g3(new q82(gz5Var, file, str, gz5Var.a, obj2, b));
            }
        }
        ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, (byte) 27), 0L);
    }
}
