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
        qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
        mq5 mq5Var = qe4Var.F;
        if (mq5Var != null) {
            mq5Var.b.u.remove(str);
            i2 = i;
            ol.d3(new br1(mq5Var, str, i2, mq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof t87) && i2 == 0) {
            ms3 downloadController = qe4Var.getDownloadController();
            t87 t87Var = (t87) obj;
            downloadController.getClass();
            ol.d3(new fj7(downloadController, t87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new hs3(downloadController, t87Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ae4 ae4Var, File file) {
        Object obj = this.a;
        qe4 qe4Var = this.e;
        if (!ae4Var.y && ae4Var.z) {
            qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
            return;
        }
        af4 F = qe4.F(obj);
        if (F != null) {
            bf4 bf4Var = qe4Var.getFileLoader().d;
            bf4Var.getClass();
            if (file != null) {
                bf4Var.h(new dx2(bf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof t87) {
            t87 t87Var = (t87) obj;
            if (this.b != null && t87Var.P) {
                ms3 downloadController = qe4Var.getDownloadController();
                downloadController.getClass();
                if (t87Var.F0() != null) {
                    ol.d3(new js3(downloadController, t87Var.F0(), t87Var, (byte) 1));
                }
            }
        }
        if (!ae4Var.y) {
            qe4Var.x.remove(this.c);
            mq5 mq5Var = qe4Var.F;
            if (mq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                mq5Var.b.u.remove(str);
                ol.d3(new l62(mq5Var, file, str, mq5Var.a, obj2, b));
            }
        }
        qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
    }
}
