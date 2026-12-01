package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class td4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final vd4 e;

    public td4(vd4 vd4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = vd4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.fd4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td4.a(fd4, long, long):void");
    }

    public final void b(fd4 fd4Var, int i) {
        int i2;
        Object obj = this.a;
        vd4 vd4Var = this.e;
        ConcurrentHashMap concurrentHashMap = vd4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, (byte) 27), 0L);
        sp5 sp5Var = vd4Var.F;
        if (sp5Var != null) {
            sp5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new oq1(sp5Var, str, i2, sp5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof a87) && i2 == 0) {
            tr3 downloadController = vd4Var.getDownloadController();
            a87 a87Var = (a87) obj;
            downloadController.getClass();
            gl.d3(new mi7(downloadController, a87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new or3(downloadController, a87Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(fd4 fd4Var, File file) {
        Object obj = this.a;
        vd4 vd4Var = this.e;
        if (!fd4Var.y && fd4Var.z) {
            vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, (byte) 27), 0L);
            return;
        }
        fe4 F = vd4.F(obj);
        if (F != null) {
            ge4 ge4Var = vd4Var.getFileLoader().d;
            ge4Var.getClass();
            if (file != null) {
                ge4Var.h(new kw2(ge4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof a87) {
            a87 a87Var = (a87) obj;
            if (this.b != null && a87Var.P) {
                tr3 downloadController = vd4Var.getDownloadController();
                downloadController.getClass();
                if (a87Var.F0() != null) {
                    gl.d3(new qr3(downloadController, a87Var.F0(), a87Var, (byte) 1));
                }
            }
        }
        if (!fd4Var.y) {
            vd4Var.x.remove(this.c);
            sp5 sp5Var = vd4Var.F;
            if (sp5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                sp5Var.b.u.remove(str);
                gl.d3(new y52(sp5Var, file, str, sp5Var.a, obj2, b));
            }
        }
        vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, (byte) 27), 0L);
    }
}
