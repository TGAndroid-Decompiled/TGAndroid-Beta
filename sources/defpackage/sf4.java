package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class sf4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final uf4 e;

    public sf4(uf4 uf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = uf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ef4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf4.a(ef4, long, long):void");
    }

    public final void b(ef4 ef4Var, int i) {
        int i2;
        Object obj = this.a;
        uf4 uf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = uf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, (byte) 27), 0L);
        pt5 pt5Var = uf4Var.F;
        if (pt5Var != null) {
            pt5Var.b.u.remove(str);
            i2 = i;
            bm.g3(new cr1(pt5Var, str, i2, pt5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof fc7) && i2 == 0) {
            ot3 downloadController = uf4Var.getDownloadController();
            fc7 fc7Var = (fc7) obj;
            downloadController.getClass();
            bm.g3(new um7(downloadController, fc7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new jt3(downloadController, fc7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ef4 ef4Var, File file) {
        Object obj = this.a;
        uf4 uf4Var = this.e;
        if (!ef4Var.z && ef4Var.A) {
            uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, (byte) 27), 0L);
            return;
        }
        fg4 G = uf4.G(obj);
        if (G != null) {
            gg4 gg4Var = uf4Var.getFileLoader().d;
            gg4Var.getClass();
            if (file != null) {
                gg4Var.i(new n13(gg4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof fc7) {
            fc7 fc7Var = (fc7) obj;
            if (this.b != null && fc7Var.P) {
                ot3 downloadController = uf4Var.getDownloadController();
                downloadController.getClass();
                if (fc7Var.I0() != null) {
                    bm.g3(new lt3(downloadController, fc7Var.I0(), fc7Var, (byte) 1));
                }
            }
        }
        if (!ef4Var.z) {
            uf4Var.x.remove(this.c);
            pt5 pt5Var = uf4Var.F;
            if (pt5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                pt5Var.b.u.remove(str);
                bm.g3(new l62(pt5Var, file, str, pt5Var.a, obj2, b));
            }
        }
        uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, (byte) 27), 0L);
    }
}
