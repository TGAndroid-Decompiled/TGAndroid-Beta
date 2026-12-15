package defpackage;

import java.util.ArrayList;
public final class c3c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public c3c(String str) {
        this.b = str;
    }

    public static void a(b3c b3cVar) {
        if (b3cVar != null) {
            if (b3cVar.b < 0) {
                c3c c3cVar = b3cVar.e;
                int i = c3cVar.a;
                c3cVar.a = i - 1;
                b3cVar.d = i;
            }
            b3cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(c3c c3cVar) {
        if (c3cVar != null) {
            ArrayList arrayList = c3cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - c3cVar.c;
            StringBuilder sb = new StringBuilder(c3cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((b3c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            cg4.b(sb.toString());
        }
    }

    public static void c(c3c c3cVar, String str) {
        if (c3cVar != null) {
            c3cVar.d.add(new b3c(c3cVar, str));
        }
    }

    public static b3c d(c3c c3cVar, String str) {
        if (c3cVar != null) {
            b3c b3cVar = new b3c(c3cVar, str);
            c3cVar.d.add(b3cVar);
            return b3cVar;
        }
        return null;
    }
}
