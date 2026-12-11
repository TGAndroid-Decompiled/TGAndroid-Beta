package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class ld3 implements oa4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final w27 f = new w27(new kc3((byte) 12));
    public static final w27 h = new w27(new kc3((byte) 13));
    public dh9 a;
    public rrf b = new rrf((byte) 17);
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
                arrayList.add(new nb(1));
                return;
            case 3:
                arrayList.add(new jk(1));
                return;
            case 4:
                la4 A = f.A(0);
                if (A != null) {
                    arrayList.add(A);
                    return;
                } else {
                    arrayList.add(new ln4());
                    return;
                }
            case 5:
                arrayList.add(new oq4());
                return;
            case 6:
                arrayList.add(new rr6(this.b, 0));
                return;
            case 7:
                arrayList.add(new dn7(1));
                return;
            case 8:
                rrf rrfVar = this.b;
                int g = 512 | pu4.g(3);
                zt5 zt5Var = bu5.b;
                arrayList.add(new pu4(rrfVar, g, null, dh9.e, null));
                arrayList.add(new ln7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new s59());
                return;
            case 11:
                if (this.a == null) {
                    zt5 zt5Var2 = bu5.b;
                    this.a = dh9.e;
                }
                arrayList.add(new rec(1, 0, this.b, new d1c(0L), new pd(0, this.a, (byte) 6)));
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
                arrayList.add(new jl5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                la4 A2 = h.A(new Object[0]);
                if (A2 != null) {
                    arrayList.add(A2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new ae0(0, this.b));
                return;
            case 17:
                arrayList.add(new in0((byte) 1));
                return;
            case 18:
                arrayList.add(new de0((byte) 1));
                return;
            case 19:
                arrayList.add(new in0((byte) 0));
                return;
            case 20:
                arrayList.add(new jl5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new de0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized la4[] g(Uri uri, Map map) {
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
        int a = hue.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = hue.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (la4[]) arrayList.toArray(new la4[0]);
    }
}
