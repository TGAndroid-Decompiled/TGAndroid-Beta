package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class fk4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final hk4 e;

    public fk4(hk4 hk4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = hk4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.rj4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk4.a(rj4, long, long):void");
    }

    public final void b(rj4 rj4Var, int i) {
        int i2;
        Object obj = this.a;
        hk4 hk4Var = this.e;
        ConcurrentHashMap concurrentHashMap = hk4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, (byte) 27), 0L);
        xy5 xy5Var = hk4Var.I;
        if (xy5Var != null) {
            xy5Var.b.u.remove(str);
            i2 = i;
            an.h3(new us1(xy5Var, str, i2, xy5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof vh7) && i2 == 0) {
            cx3 downloadController = hk4Var.getDownloadController();
            vh7 vh7Var = (vh7) obj;
            downloadController.getClass();
            an.h3(new ps7(downloadController, vh7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new xw3(downloadController, vh7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(rj4 rj4Var, File file) {
        Object obj = this.a;
        hk4 hk4Var = this.e;
        if (!rj4Var.z && rj4Var.A) {
            hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, (byte) 27), 0L);
            return;
        }
        tk4 G = hk4.G(obj);
        if (G != null) {
            uk4 uk4Var = hk4Var.getFileLoader().d;
            uk4Var.getClass();
            if (file != null) {
                uk4Var.i(new p33(uk4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof vh7) {
            vh7 vh7Var = (vh7) obj;
            if (this.b != null && vh7Var.P) {
                cx3 downloadController = hk4Var.getDownloadController();
                downloadController.getClass();
                if (vh7Var.I0() != null) {
                    an.h3(new zw3(downloadController, vh7Var.I0(), vh7Var, (byte) 1));
                }
            }
        }
        if (!rj4Var.z) {
            hk4Var.x.remove(this.c);
            xy5 xy5Var = hk4Var.I;
            if (xy5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                xy5Var.b.u.remove(str);
                an.h3(new j82(xy5Var, file, str, xy5Var.a, obj2, b));
            }
        }
        hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, (byte) 27), 0L);
    }
}
