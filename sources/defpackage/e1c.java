package defpackage;

import java.util.ArrayList;
public final class e1c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public e1c(String str) {
        this.b = str;
    }

    public static void a(d1c d1cVar) {
        if (d1cVar != null) {
            if (d1cVar.b < 0) {
                e1c e1cVar = d1cVar.e;
                int i = e1cVar.a;
                e1cVar.a = i - 1;
                d1cVar.d = i;
            }
            d1cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(e1c e1cVar) {
        if (e1cVar != null) {
            ArrayList arrayList = e1cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - e1cVar.c;
            StringBuilder sb = new StringBuilder(e1cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((d1c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            mf4.b(sb.toString());
        }
    }

    public static void c(e1c e1cVar, String str) {
        if (e1cVar != null) {
            e1cVar.d.add(new d1c(e1cVar, str));
        }
    }

    public static d1c d(e1c e1cVar, String str) {
        if (e1cVar != null) {
            d1c d1cVar = new d1c(e1cVar, str);
            e1cVar.d.add(d1cVar);
            return d1cVar;
        }
        return null;
    }
}
