package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class cd3 implements ha4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final y17 f = new y17(new cc3((byte) 12));
    public static final y17 h = new y17(new cc3((byte) 13));
    public yf9 a;
    public arf b = new arf((byte) 17);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new f4());
                return;
            case 1:
                arrayList.add(new h4());
                return;
            case 2:
                arrayList.add(new lb(1));
                return;
            case 3:
                arrayList.add(new yj(1));
                return;
            case 4:
                ea4 I = f.I(0);
                if (I != null) {
                    arrayList.add(I);
                    return;
                } else {
                    arrayList.add(new gn4());
                    return;
                }
            case 5:
                arrayList.add(new iq4());
                return;
            case 6:
                arrayList.add(new fq6(this.b, 0));
                return;
            case 7:
                arrayList.add(new em7(1));
                return;
            case 8:
                arf arfVar = this.b;
                int g = 512 | iu4.g(3);
                ps5 ps5Var = rs5.b;
                arrayList.add(new iu4(arfVar, g, null, yf9.e, null));
                arrayList.add(new mm7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new k49());
                return;
            case 11:
                if (this.a == null) {
                    ps5 ps5Var2 = rs5.b;
                    this.a = yf9.e;
                }
                arrayList.add(new wdc(1, 0, this.b, new h0c(0L), new md(0, this.a, (byte) 6)));
                return;
            case 12:
                ?? obj = new Object();
                obj.c = (byte) 0;
                obj.d = -1L;
                obj.f = -1;
                obj.g = -1L;
                arrayList.add(obj);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new ak5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                ea4 I2 = h.I(new Object[0]);
                if (I2 != null) {
                    arrayList.add(I2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new qd0(0, this.b));
                return;
            case 17:
                arrayList.add(new xm0((byte) 1));
                return;
            case 18:
                arrayList.add(new td0((byte) 1));
                return;
            case 19:
                arrayList.add(new xm0((byte) 0));
                return;
            case 20:
                arrayList.add(new ak5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new td0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized ea4[] g(Uri uri, Map map) {
        ArrayList arrayList;
        String str;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        if (list != null && !list.isEmpty()) {
            str = (String) list.get(0);
        } else {
            str = null;
        }
        int a = rte.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = rte.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ea4[]) arrayList.toArray(new ea4[0]);
    }
}
