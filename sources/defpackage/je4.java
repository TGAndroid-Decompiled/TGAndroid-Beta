package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class je4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final le4 e;

    public je4(le4 le4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = le4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.wd4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je4.a(wd4, long, long):void");
    }

    public final void b(wd4 wd4Var, int i) {
        int i2;
        Object obj = this.a;
        le4 le4Var = this.e;
        ConcurrentHashMap concurrentHashMap = le4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, (byte) 28), 0L);
        pe peVar = le4Var.I;
        if (peVar != null) {
            ((sq5) peVar.c).u.remove(str);
            i2 = i;
            pm.h3(new rq1(peVar, str, i2, peVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof z77) && i2 == 0) {
            ls3 downloadController = le4Var.getDownloadController();
            z77 z77Var = (z77) obj;
            downloadController.getClass();
            pm.h3(new rg7(downloadController, z77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new gs3(downloadController, z77Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(wd4 wd4Var, File file) {
        Object obj = this.a;
        le4 le4Var = this.e;
        if (!wd4Var.y && wd4Var.z) {
            le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, (byte) 28), 0L);
            return;
        }
        xe4 G = le4.G(obj);
        if (G != null) {
            ye4 ye4Var = le4Var.getFileLoader().d;
            ye4Var.getClass();
            if (file != null) {
                ye4Var.i(new ov2(ye4Var, file, G, (byte) 29));
            }
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            if (this.b != null && z77Var.P) {
                ls3 downloadController = le4Var.getDownloadController();
                downloadController.getClass();
                if (z77Var.I0() != null) {
                    pm.h3(new is3(downloadController, z77Var.I0(), z77Var, (byte) 1));
                }
            }
        }
        if (!wd4Var.y) {
            le4Var.x.remove(this.c);
            pe peVar = le4Var.I;
            if (peVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                ((sq5) peVar.c).u.remove(str);
                pm.h3(new g52(peVar, file, str, peVar.b, obj2, b));
            }
        }
        le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, (byte) 28), 0L);
    }
}
