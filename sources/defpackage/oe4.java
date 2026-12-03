package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class oe4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final qe4 e;

    public oe4(qe4 qe4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = qe4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ae4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe4.a(ae4, long, long):void");
    }

    public final void b(ae4 ae4Var, int i) {
        int i2;
        Object obj = this.a;
        qe4 qe4Var = this.e;
        ConcurrentHashMap concurrentHashMap = qe4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
        nq5 nq5Var = qe4Var.F;
        if (nq5Var != null) {
            nq5Var.b.u.remove(str);
            i2 = i;
            pl.e3(new cr1(nq5Var, str, i2, nq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof u87) && i2 == 0) {
            ns3 downloadController = qe4Var.getDownloadController();
            u87 u87Var = (u87) obj;
            downloadController.getClass();
            pl.e3(new fj7(downloadController, u87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new is3(downloadController, u87Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ae4 ae4Var, File file) {
        Object obj = this.a;
        qe4 qe4Var = this.e;
        if (!ae4Var.y && ae4Var.z) {
            qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
            return;
        }
        bf4 F = qe4.F(obj);
        if (F != null) {
            cf4 cf4Var = qe4Var.getFileLoader().d;
            cf4Var.getClass();
            if (file != null) {
                cf4Var.i(new ex2(cf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof u87) {
            u87 u87Var = (u87) obj;
            if (this.b != null && u87Var.P) {
                ns3 downloadController = qe4Var.getDownloadController();
                downloadController.getClass();
                if (u87Var.F0() != null) {
                    pl.e3(new ks3(downloadController, u87Var.F0(), u87Var, (byte) 1));
                }
            }
        }
        if (!ae4Var.y) {
            qe4Var.x.remove(this.c);
            nq5 nq5Var = qe4Var.F;
            if (nq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                nq5Var.b.u.remove(str);
                pl.e3(new m62(nq5Var, file, str, nq5Var.a, obj2, b));
            }
        }
        qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
    }
}
