package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class mb3 implements q84 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final th2 f = new th2(new ma3((byte) 10));
    public static final th2 h = new th2(new ma3((byte) 11));
    public rb9 a;
    public rlf b = new rlf((byte) 17);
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
                arrayList.add(new kb(1));
                return;
            case 3:
                arrayList.add(new pj(1));
                return;
            case 4:
                n84 s = f.s(0);
                if (s != null) {
                    arrayList.add(s);
                    return;
                } else {
                    arrayList.add(new al4());
                    return;
                }
            case 5:
                arrayList.add(new eo4());
                return;
            case 6:
                arrayList.add(new an6(this.b, 0));
                return;
            case 7:
                arrayList.add(new aj7(1));
                return;
            case 8:
                rlf rlfVar = this.b;
                int g = 512 | es4.g(3);
                mp5 mp5Var = op5.b;
                arrayList.add(new es4(rlfVar, g, null, rb9.e, null));
                arrayList.add(new ij7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new yz8());
                return;
            case 11:
                if (this.a == null) {
                    mp5 mp5Var2 = op5.b;
                    this.a = rb9.e;
                }
                arrayList.add(new z8c(1, 0, this.b, new kvb(0L), new dd(0, this.a, (byte) 6)));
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
                arrayList.add(new vg5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                n84 s2 = h.s(new Object[0]);
                if (s2 != null) {
                    arrayList.add(s2);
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
                arrayList.add(new vg5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new vc0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized n84[] f(Uri uri, Map map) {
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
        int a = wne.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = wne.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (n84[]) arrayList.toArray(new n84[0]);
    }
}
