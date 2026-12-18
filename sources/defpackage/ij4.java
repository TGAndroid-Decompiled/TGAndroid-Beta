package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ij4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final kj4 e;

    public ij4(kj4 kj4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = kj4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ui4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij4.a(ui4, long, long):void");
    }

    public final void b(ui4 ui4Var, int i) {
        int i2;
        Object obj = this.a;
        kj4 kj4Var = this.e;
        ConcurrentHashMap concurrentHashMap = kj4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, (byte) 25), 0L);
        zx5 zx5Var = kj4Var.I;
        if (zx5Var != null) {
            zx5Var.b.u.remove(str);
            i2 = i;
            cm.f3(new cs1(zx5Var, str, i2, zx5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof ug7) && i2 == 0) {
            bw3 downloadController = kj4Var.getDownloadController();
            ug7 ug7Var = (ug7) obj;
            downloadController.getClass();
            cm.f3(new ir7(downloadController, ug7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new wv3(downloadController, ug7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ui4 ui4Var, File file) {
        Object obj = this.a;
        kj4 kj4Var = this.e;
        if (!ui4Var.y && ui4Var.z) {
            kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, (byte) 25), 0L);
            return;
        }
        wj4 F = kj4.F(obj);
        if (F != null) {
            xj4 xj4Var = kj4Var.getFileLoader().d;
            xj4Var.getClass();
            if (file != null) {
                xj4Var.i(new l43(xj4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            if (this.b != null && ug7Var.P) {
                bw3 downloadController = kj4Var.getDownloadController();
                downloadController.getClass();
                if (ug7Var.F0() != null) {
                    cm.f3(new yv3(downloadController, ug7Var.F0(), ug7Var, (byte) 1));
                }
            }
        }
        if (!ui4Var.y) {
            kj4Var.x.remove(this.c);
            zx5 zx5Var = kj4Var.I;
            if (zx5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                zx5Var.b.u.remove(str);
                cm.f3(new t72(zx5Var, file, str, zx5Var.a, obj2, b));
            }
        }
        kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, (byte) 25), 0L);
    }
}
