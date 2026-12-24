package defpackage;

import java.util.ArrayList;
public final class px2 extends zmd {
    public final byte b;

    public px2(String str, tmd tmdVar, int i, byte b) {
        super(str, tmdVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        tmd tmdVar = this.a;
        switch (b) {
            case 0:
                try {
                    tmdVar.b();
                    return;
                } catch (umd e) {
                    vq4 vq4Var = tmdVar.d;
                    vq4Var.d(e);
                    ArrayList arrayList = (ArrayList) vq4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        yf5 yf5Var = (yf5) obj;
                        try {
                            try {
                                cn.g3(new u27(yf5Var.c, (tmd) vq4Var.b, yf5Var.a, "connect error: ".concat(zf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            yf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                tmdVar.d();
                return;
        }
    }
}
