package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rc4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final tc4 e;

    public rc4(tc4 tc4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = tc4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.dc4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc4.a(dc4, long, long):void");
    }

    public final void b(dc4 dc4Var, int i) {
        int i2;
        Object obj = this.a;
        tc4 tc4Var = this.e;
        ConcurrentHashMap concurrentHashMap = tc4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, (byte) 28), 0L);
        rn5 rn5Var = tc4Var.F;
        if (rn5Var != null) {
            rn5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new cq1(rn5Var, str, i2, rn5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof y57) && i2 == 0) {
            vq3 downloadController = tc4Var.getDownloadController();
            y57 y57Var = (y57) obj;
            downloadController.getClass();
            gl.d3(new ig7(downloadController, y57Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new qq3(downloadController, y57Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.F(2);
        }
    }

    public final void c(dc4 dc4Var, File file) {
        Object obj = this.a;
        tc4 tc4Var = this.e;
        if (!dc4Var.y && dc4Var.z) {
            tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, (byte) 28), 0L);
            return;
        }
        dd4 F = tc4.F(obj);
        if (F != null) {
            ed4 ed4Var = tc4Var.getFileLoader().d;
            ed4Var.getClass();
            if (file != null) {
                ed4Var.h(new lv2(ed4Var, file, F, (byte) 29));
            }
        }
        if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            if (this.b != null && y57Var.P) {
                vq3 downloadController = tc4Var.getDownloadController();
                downloadController.getClass();
                if (y57Var.F0() != null) {
                    gl.d3(new sq3(downloadController, y57Var.F0(), y57Var, (byte) 1));
                }
            }
        }
        if (!dc4Var.y) {
            tc4Var.x.remove(this.c);
            rn5 rn5Var = tc4Var.F;
            if (rn5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                rn5Var.b.u.remove(str);
                gl.d3(new g52(rn5Var, file, str, rn5Var.a, obj2, b));
            }
        }
        tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, (byte) 28), 0L);
    }
}
