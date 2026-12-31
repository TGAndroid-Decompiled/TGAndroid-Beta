package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class fc3 implements z94 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final e17 f = new e17(new ta3((byte) 17));
    public static final e17 h = new e17(new ta3((byte) 18));
    public wd9 a;
    public jri b = new jri((byte) 18);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new h4());
                return;
            case 1:
                arrayList.add(new j4());
                return;
            case 2:
                arrayList.add(new ob(1));
                return;
            case 3:
                arrayList.add(new yk(1));
                return;
            case 4:
                w94 k = f.k(0);
                if (k != null) {
                    arrayList.add(k);
                    return;
                } else {
                    arrayList.add(new km4());
                    return;
                }
            case 5:
                arrayList.add(new np4());
                return;
            case 6:
                arrayList.add(new cq6(this.b, 0));
                return;
            case 7:
                arrayList.add(new bl7(1));
                return;
            case 8:
                jri jriVar = this.b;
                int g = 512 | st4.g(3);
                mp4 mp4Var = vr5.b;
                arrayList.add(new st4(jriVar, g, null, wd9.e, null));
                arrayList.add(new jl7(this.b, 0 | 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new q29());
                return;
            case 11:
                if (this.a == null) {
                    mp4 mp4Var2 = vr5.b;
                    this.a = wd9.e;
                }
                arrayList.add(new kdf(1, 0, this.b, new yze(0L), new pe(0, this.a, (byte) 6)));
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
                arrayList.add(new ij5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                w94 k2 = h.k(new Object[0]);
                if (k2 != null) {
                    arrayList.add(k2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new me0(0, this.b));
                return;
            case 17:
                arrayList.add(new tn0((byte) 1));
                return;
            case 18:
                arrayList.add(new pe0((byte) 1));
                return;
            case 19:
                arrayList.add(new tn0((byte) 0));
                return;
            case 20:
                arrayList.add(new ij5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new pe0((byte) 0));
                return;
        }
    }

    public final synchronized void b() {
    }

    @Override
    public final synchronized w94[] i(Uri uri, Map map) {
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
        int a = zwh.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = zwh.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (w94[]) arrayList.toArray(new w94[0]);
    }
}
