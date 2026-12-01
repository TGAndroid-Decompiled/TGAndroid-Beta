package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class sd4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final ud4 e;

    public sd4(ud4 ud4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ud4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ed4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd4.a(ed4, long, long):void");
    }

    public final void b(ed4 ed4Var, int i) {
        int i2;
        Object obj = this.a;
        ud4 ud4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ud4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, (byte) 27), 0L);
        rp5 rp5Var = ud4Var.F;
        if (rp5Var != null) {
            rp5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new oq1(rp5Var, str, i2, rp5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof z77) && i2 == 0) {
            sr3 downloadController = ud4Var.getDownloadController();
            z77 z77Var = (z77) obj;
            downloadController.getClass();
            gl.d3(new li7(downloadController, z77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new nr3(downloadController, z77Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ed4 ed4Var, File file) {
        Object obj = this.a;
        ud4 ud4Var = this.e;
        if (!ed4Var.y && ed4Var.z) {
            ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, (byte) 27), 0L);
            return;
        }
        ee4 F = ud4.F(obj);
        if (F != null) {
            fe4 fe4Var = ud4Var.getFileLoader().d;
            fe4Var.getClass();
            if (file != null) {
                fe4Var.h(new kw2(fe4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            if (this.b != null && z77Var.P) {
                sr3 downloadController = ud4Var.getDownloadController();
                downloadController.getClass();
                if (z77Var.F0() != null) {
                    gl.d3(new pr3(downloadController, z77Var.F0(), z77Var, (byte) 1));
                }
            }
        }
        if (!ed4Var.y) {
            ud4Var.x.remove(this.c);
            rp5 rp5Var = ud4Var.F;
            if (rp5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                rp5Var.b.u.remove(str);
                gl.d3(new y52(rp5Var, file, str, rp5Var.a, obj2, b));
            }
        }
        ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, (byte) 27), 0L);
    }
}
