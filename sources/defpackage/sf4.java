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
        uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, (byte) 25), 0L);
        zs5 zs5Var = uf4Var.F;
        if (zs5Var != null) {
            zs5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1(zs5Var, str, i2, zs5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof xa7) && i2 == 0) {
            it3 downloadController = uf4Var.getDownloadController();
            xa7 xa7Var = (xa7) obj;
            downloadController.getClass();
            bm.f3(new ml7(downloadController, xa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new dt3(downloadController, xa7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ef4 ef4Var, File file) {
        Object obj = this.a;
        uf4 uf4Var = this.e;
        if (!ef4Var.y && ef4Var.z) {
            uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, (byte) 25), 0L);
            return;
        }
        fg4 F = uf4.F(obj);
        if (F != null) {
            gg4 gg4Var = uf4Var.getFileLoader().d;
            gg4Var.getClass();
            if (file != null) {
                gg4Var.i(new g33(gg4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            if (this.b != null && xa7Var.P) {
                it3 downloadController = uf4Var.getDownloadController();
                downloadController.getClass();
                if (xa7Var.F0() != null) {
                    bm.f3(new ft3(downloadController, xa7Var.F0(), xa7Var, (byte) 1));
                }
            }
        }
        if (!ef4Var.y) {
            uf4Var.x.remove(this.c);
            zs5 zs5Var = uf4Var.F;
            if (zs5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                zs5Var.b.u.remove(str);
                bm.f3(new r62(zs5Var, file, str, zs5Var.a, obj2, b));
            }
        }
        uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, (byte) 25), 0L);
    }
}
