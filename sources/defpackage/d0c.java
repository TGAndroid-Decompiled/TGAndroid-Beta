package defpackage;

import java.util.ArrayList;
public final class d0c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public d0c(String str) {
        this.b = str;
    }

    public static void a(c0c c0cVar) {
        if (c0cVar != null) {
            if (c0cVar.b < 0) {
                d0c d0cVar = c0cVar.e;
                int i = d0cVar.a;
                d0cVar.a = i - 1;
                c0cVar.d = i;
            }
            c0cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(d0c d0cVar) {
        if (d0cVar != null) {
            ArrayList arrayList = d0cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - d0cVar.c;
            StringBuilder sb = new StringBuilder(d0cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((c0c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ef4.b(sb.toString());
        }
    }

    public static void c(d0c d0cVar, String str) {
        if (d0cVar != null) {
            d0cVar.d.add(new c0c(d0cVar, str));
        }
    }

    public static c0c d(d0c d0cVar, String str) {
        if (d0cVar != null) {
            c0c c0cVar = new c0c(d0cVar, str);
            d0cVar.d.add(c0cVar);
            return c0cVar;
        }
        return null;
    }
}
