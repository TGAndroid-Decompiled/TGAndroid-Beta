package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class go5 implements Runnable {
    public final byte a;
    public final dp5 b;
    public final String c;

    public go5(dp5 dp5Var, String str, byte b) {
        this.a = b;
        this.b = dp5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dp5 dp5Var = this.b;
        switch (b) {
            case 0:
                ro5 ro5Var = (ro5) dp5Var.g.get(str);
                if (ro5Var != null) {
                    yo5 yo5Var = ro5Var.t;
                    if (yo5Var != null) {
                        yo5 yo5Var2 = new yo5(dp5Var, yo5Var.a, yo5Var.c);
                        ro5Var.t = yo5Var2;
                        dp5Var.n.add(yo5Var2);
                    }
                    dp5Var.Q(false);
                    return;
                }
                return;
            case 1:
                ro5 ro5Var2 = (ro5) dp5Var.g.get(str);
                if (ro5Var2 != null) {
                    qo5 qo5Var = ro5Var2.s;
                    if (qo5Var != null) {
                        qo5 qo5Var2 = new qo5(dp5Var, qo5Var.a);
                        ro5Var2.s = qo5Var2;
                        dp5Var.o.add(qo5Var2);
                    }
                    dp5Var.P(false);
                    return;
                }
                return;
            case 2:
                ro5 ro5Var3 = (ro5) dp5Var.g.get(str);
                if (ro5Var3 != null) {
                    ro5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                dp5Var.w.remove(str);
                return;
            default:
                String x = dp5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(ad4.z(4), str2);
                if (!file.exists()) {
                    ep5 g = ep5.g(str);
                    ro5 ro5Var4 = new ro5(dp5Var);
                    ro5Var4.m = 1;
                    ro5Var4.d = Utilities.a(str);
                    ro5Var4.f = null;
                    ro5Var4.i = g;
                    ro5Var4.g = x;
                    ro5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        ro5Var4.l = b2;
                    }
                    ro5Var4.e = str2;
                    dp5Var.g.put(str2, ro5Var4);
                    ro5Var4.q = new File(ad4.z(4), te4.o(Utilities.a(g.g), "_temp.jpg"));
                    ro5Var4.p = file;
                    qo5 qo5Var3 = new qo5(dp5Var, ro5Var4);
                    ro5Var4.s = qo5Var3;
                    dp5Var.o.add(qo5Var3);
                    dp5Var.P(false);
                    return;
                }
                return;
        }
    }
}
