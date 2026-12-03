package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class dd3 implements ia4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final o17 f = new o17(new dc3((byte) 12));
    public static final o17 h = new o17(new dc3((byte) 13));
    public te9 a;
    public lpf b = new lpf((byte) 17);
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
                fa4 E = f.E(0);
                if (E != null) {
                    arrayList.add(E);
                    return;
                } else {
                    arrayList.add(new xm4());
                    return;
                }
            case 5:
                arrayList.add(new aq4());
                return;
            case 6:
                arrayList.add(new vp6(this.b, 0));
                return;
            case 7:
                arrayList.add(new tl7(1));
                return;
            case 8:
                lpf lpfVar = this.b;
                int g = 512 | au4.g(3);
                is5 is5Var = ks5.b;
                arrayList.add(new au4(lpfVar, g, null, te9.e, null));
                arrayList.add(new bm7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new c39());
                return;
            case 11:
                if (this.a == null) {
                    is5 is5Var2 = ks5.b;
                    this.a = te9.e;
                }
                arrayList.add(new hcc(1, 0, this.b, new ryb(0L), new md(0, this.a, (byte) 6)));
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
                arrayList.add(new sj5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                fa4 E2 = h.E(new Object[0]);
                if (E2 != null) {
                    arrayList.add(E2);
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
                arrayList.add(new sj5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new td0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized fa4[] f(Uri uri, Map map) {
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
        int a = bse.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = bse.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (fa4[]) arrayList.toArray(new fa4[0]);
    }
}
