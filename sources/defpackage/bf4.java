package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bf4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final df4 e;

    public bf4(df4 df4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = df4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.ne4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf4.a(ne4, long, long):void");
    }

    public final void b(ne4 ne4Var, int i) {
        int i2;
        Object obj = this.a;
        df4 df4Var = this.e;
        ConcurrentHashMap concurrentHashMap = df4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, (byte) 27), 0L);
        br5 br5Var = df4Var.F;
        if (br5Var != null) {
            br5Var.b.u.remove(str);
            i2 = i;
            ul.e3(new hr1(br5Var, str, i2, br5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof k97) && i2 == 0) {
            ss3 downloadController = df4Var.getDownloadController();
            k97 k97Var = (k97) obj;
            downloadController.getClass();
            ul.e3(new wj7(downloadController, k97Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ns3(downloadController, k97Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(ne4 ne4Var, File file) {
        Object obj = this.a;
        df4 df4Var = this.e;
        if (!ne4Var.y && ne4Var.z) {
            df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, (byte) 27), 0L);
            return;
        }
        of4 F = df4.F(obj);
        if (F != null) {
            pf4 pf4Var = df4Var.getFileLoader().d;
            pf4Var.getClass();
            if (file != null) {
                pf4Var.i(new ix2(pf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            if (this.b != null && k97Var.P) {
                ss3 downloadController = df4Var.getDownloadController();
                downloadController.getClass();
                if (k97Var.F0() != null) {
                    ul.e3(new ps3(downloadController, k97Var.F0(), k97Var, (byte) 1));
                }
            }
        }
        if (!ne4Var.y) {
            df4Var.x.remove(this.c);
            br5 br5Var = df4Var.F;
            if (br5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                br5Var.b.u.remove(str);
                ul.e3(new q62(br5Var, file, str, br5Var.a, obj2, b));
            }
        }
        df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, (byte) 27), 0L);
    }
}
