package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ng4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final pg4 e;

    public ng4(pg4 pg4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = pg4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ag4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng4.a(ag4, long, long):void");
    }

    public final void b(ag4 ag4Var, int i) {
        int i2;
        Object obj = this.a;
        pg4 pg4Var = this.e;
        ConcurrentHashMap concurrentHashMap = pg4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, (byte) 28), 0L);
        ne neVar = pg4Var.I;
        if (neVar != null) {
            ((zt5) neVar.c).u.remove(str);
            i2 = i;
            nm.h3(new kr1(neVar, str, i2, neVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof dc7) && i2 == 0) {
            bu3 downloadController = pg4Var.getDownloadController();
            dc7 dc7Var = (dc7) obj;
            downloadController.getClass();
            nm.h3(new qm7(downloadController, dc7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new wt3(downloadController, dc7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ag4 ag4Var, File file) {
        Object obj = this.a;
        pg4 pg4Var = this.e;
        if (!ag4Var.y && ag4Var.z) {
            pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, (byte) 28), 0L);
            return;
        }
        bh4 G = pg4.G(obj);
        if (G != null) {
            ch4 ch4Var = pg4Var.getFileLoader().d;
            ch4Var.getClass();
            if (file != null) {
                ch4Var.i(new ex2(ch4Var, file, G, (byte) 29));
            }
        }
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            if (this.b != null && dc7Var.P) {
                bu3 downloadController = pg4Var.getDownloadController();
                downloadController.getClass();
                if (dc7Var.I0() != null) {
                    nm.h3(new yt3(downloadController, dc7Var.I0(), dc7Var, (byte) 1));
                }
            }
        }
        if (!ag4Var.y) {
            pg4Var.x.remove(this.c);
            ne neVar = pg4Var.I;
            if (neVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                ((zt5) neVar.c).u.remove(str);
                nm.h3(new k62(neVar, file, str, neVar.b, obj2, b));
            }
        }
        pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, (byte) 28), 0L);
    }
}
