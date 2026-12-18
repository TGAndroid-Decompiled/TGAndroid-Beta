package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class uf3 implements se4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final yk2 f = new yk2(new ie3((byte) 17));
    public static final yk2 h = new yk2(new ie3((byte) 18));
    public hp9 a;
    public jsf b = new jsf((byte) 18);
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
                arrayList.add(new lk(1));
                return;
            case 4:
                pe4 v = f.v(0);
                if (v != null) {
                    arrayList.add(v);
                    return;
                } else {
                    arrayList.add(new ur4());
                    return;
                }
            case 5:
                arrayList.add(new av4());
                return;
            case 6:
                arrayList.add(new ly6(this.b, 0));
                return;
            case 7:
                arrayList.add(new xt7(1));
                return;
            case 8:
                jsf jsfVar = this.b;
                int g = 512 | iz4.g(3);
                xu4 xu4Var = uz5.b;
                arrayList.add(new iz4(jsfVar, g, null, hp9.e, null));
                arrayList.add(new fu7(this.b, 0 | 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new rd9());
                return;
            case 11:
                if (this.a == null) {
                    xu4 xu4Var2 = uz5.b;
                    this.a = hp9.e;
                }
                arrayList.add(new kpc(1, 0, this.b, new pbc(0L), new rd(0, this.a, (byte) 5)));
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
                arrayList.add(new br5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                pe4 v2 = h.v(new Object[0]);
                if (v2 != null) {
                    arrayList.add(v2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new me0(0, this.b));
                return;
            case 17:
                arrayList.add(new zn0((byte) 1));
                return;
            case 18:
                arrayList.add(new pe0((byte) 1));
                return;
            case 19:
                arrayList.add(new zn0((byte) 0));
                return;
            case 20:
                arrayList.add(new br5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new pe0((byte) 0));
                return;
        }
    }

    public final synchronized void b() {
    }

    @Override
    public final synchronized pe4[] e(Uri uri, Map map) {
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
        int a = d8f.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = d8f.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (pe4[]) arrayList.toArray(new pe4[0]);
    }
}
