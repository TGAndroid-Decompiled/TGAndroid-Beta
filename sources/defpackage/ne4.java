package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ne4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final pe4 e;

    public ne4(pe4 pe4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = pe4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.zd4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne4.a(zd4, long, long):void");
    }

    public final void b(zd4 zd4Var, int i) {
        int i2;
        Object obj = this.a;
        pe4 pe4Var = this.e;
        ConcurrentHashMap concurrentHashMap = pe4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, (byte) 27), 0L);
        lq5 lq5Var = pe4Var.F;
        if (lq5Var != null) {
            lq5Var.b.u.remove(str);
            i2 = i;
            ol.d3(new br1(lq5Var, str, i2, lq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof s87) && i2 == 0) {
            ms3 downloadController = pe4Var.getDownloadController();
            s87 s87Var = (s87) obj;
            downloadController.getClass();
            ol.d3(new ej7(downloadController, s87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new hs3(downloadController, s87Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(zd4 zd4Var, File file) {
        Object obj = this.a;
        pe4 pe4Var = this.e;
        if (!zd4Var.y && zd4Var.z) {
            pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, (byte) 27), 0L);
            return;
        }
        ze4 F = pe4.F(obj);
        if (F != null) {
            af4 af4Var = pe4Var.getFileLoader().d;
            af4Var.getClass();
            if (file != null) {
                af4Var.h(new dx2(af4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            if (this.b != null && s87Var.P) {
                ms3 downloadController = pe4Var.getDownloadController();
                downloadController.getClass();
                if (s87Var.F0() != null) {
                    ol.d3(new js3(downloadController, s87Var.F0(), s87Var, (byte) 1));
                }
            }
        }
        if (!zd4Var.y) {
            pe4Var.x.remove(this.c);
            lq5 lq5Var = pe4Var.F;
            if (lq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                lq5Var.b.u.remove(str);
                ol.d3(new l62(lq5Var, file, str, lq5Var.a, obj2, b));
            }
        }
        pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, (byte) 27), 0L);
    }
}
