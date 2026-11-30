package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class pb3 implements s84 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final uh2 f = new uh2(new pa3((byte) 12));
    public static final uh2 h = new uh2(new pa3((byte) 13));
    public yc9 a;
    public jnf b = new jnf((byte) 17);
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
                arrayList.add(new qj(1));
                return;
            case 4:
                p84 F = f.F(0);
                if (F != null) {
                    arrayList.add(F);
                    return;
                } else {
                    arrayList.add(new fl4());
                    return;
                }
            case 5:
                arrayList.add(new jo4());
                return;
            case 6:
                arrayList.add(new do6(this.b, 0));
                return;
            case 7:
                arrayList.add(new ck7(1));
                return;
            case 8:
                jnf jnfVar = this.b;
                int g = 512 | js4.g(3);
                qq5 qq5Var = sq5.b;
                arrayList.add(new js4(jnfVar, g, null, yc9.e, null));
                arrayList.add(new kk7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new h19());
                return;
            case 11:
                if (this.a == null) {
                    qq5 qq5Var2 = sq5.b;
                    this.a = yc9.e;
                }
                arrayList.add(new gac(1, 0, this.b, new rwb(0L), new ed(0, this.a, (byte) 6)));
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
                arrayList.add(new zh5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                p84 F2 = h.F(new Object[0]);
                if (F2 != null) {
                    arrayList.add(F2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new sc0(0, this.b));
                return;
            case 17:
                arrayList.add(new zl0((byte) 1));
                return;
            case 18:
                arrayList.add(new vc0((byte) 1));
                return;
            case 19:
                arrayList.add(new zl0((byte) 0));
                return;
            case 20:
                arrayList.add(new zh5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new vc0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized p84[] b(Uri uri, Map map) {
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
        int a = wpe.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wpe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (p84[]) arrayList.toArray(new p84[0]);
    }
}
