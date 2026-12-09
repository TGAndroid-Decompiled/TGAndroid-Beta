package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class nd3 implements pa4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final i37 f = new i37(new mc3((byte) 12));
    public static final i37 h = new i37(new mc3((byte) 13));
    public mh9 a;
    public zrf b = new zrf((byte) 17);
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
                arrayList.add(new ob(1));
                return;
            case 3:
                arrayList.add(new kk(1));
                return;
            case 4:
                ma4 E = f.E(0);
                if (E != null) {
                    arrayList.add(E);
                    return;
                } else {
                    arrayList.add(new mn4());
                    return;
                }
            case 5:
                arrayList.add(new qq4());
                return;
            case 6:
                arrayList.add(new sr6(this.b, 0));
                return;
            case 7:
                arrayList.add(new qn7(1));
                return;
            case 8:
                zrf zrfVar = this.b;
                int g = 512 | ru4.g(3);
                au5 au5Var = cu5.b;
                arrayList.add(new ru4(zrfVar, g, null, mh9.e, null));
                arrayList.add(new yn7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new c69());
                return;
            case 11:
                if (this.a == null) {
                    au5 au5Var2 = cu5.b;
                    this.a = mh9.e;
                }
                arrayList.add(new wec(1, 0, this.b, new i1c(0L), new qd(0, this.a, (byte) 6)));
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
                arrayList.add(new kl5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                ma4 E2 = h.E(new Object[0]);
                if (E2 != null) {
                    arrayList.add(E2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new ae0(0, this.b));
                return;
            case 17:
                arrayList.add(new hn0((byte) 1));
                return;
            case 18:
                arrayList.add(new de0((byte) 1));
                return;
            case 19:
                arrayList.add(new hn0((byte) 0));
                return;
            case 20:
                arrayList.add(new kl5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new de0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized ma4[] g(Uri uri, Map map) {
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
        int a = pue.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = pue.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (ma4[]) arrayList.toArray(new ma4[0]);
    }
}
