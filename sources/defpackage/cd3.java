package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class cd3 implements ha4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final m17 f = new m17(new cc3((byte) 12));
    public static final m17 h = new m17(new cc3((byte) 13));
    public se9 a;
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
                arrayList.add(new xj(1));
                return;
            case 4:
                ea4 E = f.E(0);
                if (E != null) {
                    arrayList.add(E);
                    return;
                } else {
                    arrayList.add(new wm4());
                    return;
                }
            case 5:
                arrayList.add(new yp4());
                return;
            case 6:
                arrayList.add(new tp6(this.b, 0));
                return;
            case 7:
                arrayList.add(new sl7(1));
                return;
            case 8:
                lpf lpfVar = this.b;
                int g = 512 | yt4.g(3);
                gs5 gs5Var = is5.b;
                arrayList.add(new yt4(lpfVar, g, null, se9.e, null));
                arrayList.add(new am7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new b39());
                return;
            case 11:
                if (this.a == null) {
                    gs5 gs5Var2 = is5.b;
                    this.a = se9.e;
                }
                arrayList.add(new gcc(1, 0, this.b, new ryb(0L), new ld(0, this.a, (byte) 6)));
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
                arrayList.add(new qj5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                ea4 E2 = h.E(new Object[0]);
                if (E2 != null) {
                    arrayList.add(E2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new pd0(0, this.b));
                return;
            case 17:
                arrayList.add(new wm0((byte) 1));
                return;
            case 18:
                arrayList.add(new sd0((byte) 1));
                return;
            case 19:
                arrayList.add(new wm0((byte) 0));
                return;
            case 20:
                arrayList.add(new qj5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new sd0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized ea4[] f(Uri uri, Map map) {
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
        return (ea4[]) arrayList.toArray(new ea4[0]);
    }
}
