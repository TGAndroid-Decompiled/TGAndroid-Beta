package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uf4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final wf4 e;

    public uf4(wf4 wf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = wf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.gf4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf4.a(gf4, long, long):void");
    }

    public final void b(gf4 gf4Var, int i) {
        int i2;
        Object obj = this.a;
        wf4 wf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = wf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, (byte) 25), 0L);
        bt5 bt5Var = wf4Var.F;
        if (bt5Var != null) {
            bt5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1(bt5Var, str, i2, bt5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof ab7) && i2 == 0) {
            kt3 downloadController = wf4Var.getDownloadController();
            ab7 ab7Var = (ab7) obj;
            downloadController.getClass();
            bm.f3(new pl7(downloadController, ab7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ft3(downloadController, ab7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(gf4 gf4Var, File file) {
        Object obj = this.a;
        wf4 wf4Var = this.e;
        if (!gf4Var.y && gf4Var.z) {
            wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, (byte) 25), 0L);
            return;
        }
        hg4 F = wf4.F(obj);
        if (F != null) {
            ig4 ig4Var = wf4Var.getFileLoader().d;
            ig4Var.getClass();
            if (file != null) {
                ig4Var.i(new g33(ig4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof ab7) {
            ab7 ab7Var = (ab7) obj;
            if (this.b != null && ab7Var.P) {
                kt3 downloadController = wf4Var.getDownloadController();
                downloadController.getClass();
                if (ab7Var.F0() != null) {
                    bm.f3(new ht3(downloadController, ab7Var.F0(), ab7Var, (byte) 1));
                }
            }
        }
        if (!gf4Var.y) {
            wf4Var.x.remove(this.c);
            bt5 bt5Var = wf4Var.F;
            if (bt5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                bt5Var.b.u.remove(str);
                bm.f3(new r62(bt5Var, file, str, bt5Var.a, obj2, b));
            }
        }
        wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, (byte) 25), 0L);
    }
}
