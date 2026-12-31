package defpackage;

import java.util.ArrayList;
public final class uze {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public uze(String str) {
        this.b = str;
    }

    public static void a(tze tzeVar) {
        if (tzeVar != null) {
            if (tzeVar.b < 0) {
                uze uzeVar = tzeVar.e;
                int i = uzeVar.a;
                uzeVar.a = i - 1;
                tzeVar.d = i;
            }
            tzeVar.b = System.currentTimeMillis();
        }
    }

    public static void b(uze uzeVar) {
        if (uzeVar != null) {
            ArrayList arrayList = uzeVar.d;
            long currentTimeMillis = System.currentTimeMillis() - uzeVar.c;
            StringBuilder sb = new StringBuilder(uzeVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((tze) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            qe4.b(sb.toString());
        }
    }

    public static void c(uze uzeVar, String str) {
        if (uzeVar != null) {
            uzeVar.d.add(new tze(uzeVar, str));
        }
    }

    public static tze d(uze uzeVar, String str) {
        if (uzeVar != null) {
            tze tzeVar = new tze(uzeVar, str);
            uzeVar.d.add(tzeVar);
            return tzeVar;
        }
        return null;
    }
}
