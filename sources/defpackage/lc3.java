package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class lc3 implements k94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final nz6 f = new nz6(new lb3((byte) 12));
    public static final nz6 h = new nz6(new lb3((byte) 13));
    public bc9 a;
    public dmf b = new dmf((byte) 17);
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
                arrayList.add(new qk(1));
                return;
            case 4:
                h94 r = f.r(0);
                if (r != null) {
                    arrayList.add(r);
                    return;
                } else {
                    arrayList.add(new il4());
                    return;
                }
            case 5:
                arrayList.add(new jo4());
                return;
            case 6:
                arrayList.add(new un6(this.b, 0));
                return;
            case 7:
                arrayList.add(new vj7(1));
                return;
            case 8:
                dmf dmfVar = this.b;
                int g = 512 | js4.g(3);
                iq5 iq5Var = kq5.b;
                arrayList.add(new js4(dmfVar, g, null, bc9.e, null));
                arrayList.add(new dk7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new g09());
                return;
            case 11:
                if (this.a == null) {
                    iq5 iq5Var2 = kq5.b;
                    this.a = bc9.e;
                }
                arrayList.add(new k9c(1, 0, this.b, new wvb(0L), new ee(0, this.a, (byte) 6)));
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
                arrayList.add(new qh5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                h94 r2 = h.r(new Object[0]);
                if (r2 != null) {
                    arrayList.add(r2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new sd0(0, this.b));
                return;
            case 17:
                arrayList.add(new zm0((byte) 1));
                return;
            case 18:
                arrayList.add(new vd0((byte) 1));
                return;
            case 19:
                arrayList.add(new zm0((byte) 0));
                return;
            case 20:
                arrayList.add(new qh5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new vd0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized h94[] f(Uri uri, Map map) {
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
        int a = noe.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = noe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (h94[]) arrayList.toArray(new h94[0]);
    }
}
