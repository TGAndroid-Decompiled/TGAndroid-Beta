package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class kk4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final mk4 e;

    public kk4(mk4 mk4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = mk4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.wj4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.a(wj4, long, long):void");
    }

    public final void b(wj4 wj4Var, int i) {
        int i2;
        Object obj = this.a;
        mk4 mk4Var = this.e;
        ConcurrentHashMap concurrentHashMap = mk4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, (byte) 27), 0L);
        cz5 cz5Var = mk4Var.I;
        if (cz5Var != null) {
            cz5Var.b.u.remove(str);
            i2 = i;
            cn.g3(new ys1(cz5Var, str, i2, cz5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof qh7) && i2 == 0) {
            gx3 downloadController = mk4Var.getDownloadController();
            qh7 qh7Var = (qh7) obj;
            downloadController.getClass();
            cn.g3(new gs7(downloadController, qh7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new bx3(downloadController, qh7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(wj4 wj4Var, File file) {
        Object obj = this.a;
        mk4 mk4Var = this.e;
        if (!wj4Var.z && wj4Var.A) {
            mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, (byte) 27), 0L);
            return;
        }
        yk4 G = mk4.G(obj);
        if (G != null) {
            zk4 zk4Var = mk4Var.getFileLoader().d;
            zk4Var.getClass();
            if (file != null) {
                zk4Var.i(new v33(zk4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof qh7) {
            qh7 qh7Var = (qh7) obj;
            if (this.b != null && qh7Var.P) {
                gx3 downloadController = mk4Var.getDownloadController();
                downloadController.getClass();
                if (qh7Var.I0() != null) {
                    cn.g3(new dx3(downloadController, qh7Var.I0(), qh7Var, (byte) 1));
                }
            }
        }
        if (!wj4Var.z) {
            mk4Var.x.remove(this.c);
            cz5 cz5Var = mk4Var.I;
            if (cz5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                cz5Var.b.u.remove(str);
                cn.g3(new o82(cz5Var, file, str, cz5Var.a, obj2, b));
            }
        }
        mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, (byte) 27), 0L);
    }
}
