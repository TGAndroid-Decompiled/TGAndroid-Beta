package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class mg4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final og4 e;

    public mg4(og4 og4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = og4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.zf4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg4.a(zf4, long, long):void");
    }

    public final void b(zf4 zf4Var, int i) {
        int i2;
        Object obj = this.a;
        og4 og4Var = this.e;
        ConcurrentHashMap concurrentHashMap = og4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, (byte) 27), 0L);
        ne neVar = og4Var.I;
        if (neVar != null) {
            ((xt5) neVar.c).u.remove(str);
            i2 = i;
            nm.h3(new ir1(neVar, str, i2, neVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof xa7) && i2 == 0) {
            au3 downloadController = og4Var.getDownloadController();
            xa7 xa7Var = (xa7) obj;
            downloadController.getClass();
            nm.h3(new ll7(downloadController, xa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new vt3(downloadController, xa7Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(zf4 zf4Var, File file) {
        Object obj = this.a;
        og4 og4Var = this.e;
        if (!zf4Var.y && zf4Var.z) {
            og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, (byte) 27), 0L);
            return;
        }
        ah4 G = og4.G(obj);
        if (G != null) {
            bh4 bh4Var = og4Var.getFileLoader().d;
            bh4Var.getClass();
            if (file != null) {
                bh4Var.i(new u03(bh4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            if (this.b != null && xa7Var.P) {
                au3 downloadController = og4Var.getDownloadController();
                downloadController.getClass();
                if (xa7Var.I0() != null) {
                    nm.h3(new xt3(downloadController, xa7Var.I0(), xa7Var, (byte) 1));
                }
            }
        }
        if (!zf4Var.y) {
            og4Var.x.remove(this.c);
            ne neVar = og4Var.I;
            if (neVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                ((xt5) neVar.c).u.remove(str);
                nm.h3(new j62(neVar, file, str, neVar.b, obj2, b));
            }
        }
        og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, (byte) 27), 0L);
    }
}
