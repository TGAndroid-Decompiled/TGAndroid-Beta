package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class id3 implements la4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final e27 f = new e27(new hc3((byte) 12));
    public static final e27 h = new e27(new hc3((byte) 13));
    public ig9 a;
    public grf b = new grf((byte) 17);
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
                arrayList.add(new ek(1));
                return;
            case 4:
                ia4 A = f.A(0);
                if (A != null) {
                    arrayList.add(A);
                    return;
                } else {
                    arrayList.add(new in4());
                    return;
                }
            case 5:
                arrayList.add(new kq4());
                return;
            case 6:
                arrayList.add(new lq6(this.b, 0));
                return;
            case 7:
                arrayList.add(new km7(1));
                return;
            case 8:
                grf grfVar = this.b;
                int g = 512 | mu4.g(3);
                ws5 ws5Var = ys5.b;
                arrayList.add(new mu4(grfVar, g, null, ig9.e, null));
                arrayList.add(new sm7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new t49());
                return;
            case 11:
                if (this.a == null) {
                    ws5 ws5Var2 = ys5.b;
                    this.a = ig9.e;
                }
                arrayList.add(new cec(1, 0, this.b, new o0c(0L), new rd(0, this.a, (byte) 6)));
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
                arrayList.add(new gk5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                ia4 A2 = h.A(new Object[0]);
                if (A2 != null) {
                    arrayList.add(A2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new vd0(0, this.b));
                return;
            case 17:
                arrayList.add(new cn0((byte) 1));
                return;
            case 18:
                arrayList.add(new yd0((byte) 1));
                return;
            case 19:
                arrayList.add(new cn0((byte) 0));
                return;
            case 20:
                arrayList.add(new gk5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new yd0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized ia4[] g(Uri uri, Map map) {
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
        int a = wte.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wte.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ia4[]) arrayList.toArray(new ia4[0]);
    }
}
