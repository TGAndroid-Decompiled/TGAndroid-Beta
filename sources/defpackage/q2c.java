package defpackage;

import java.util.ArrayList;
public final class q2c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public q2c(String str) {
        this.b = str;
    }

    public static void a(p2c p2cVar) {
        if (p2cVar != null) {
            if (p2cVar.b < 0) {
                q2c q2cVar = p2cVar.e;
                int i = q2cVar.a;
                q2cVar.a = i - 1;
                p2cVar.d = i;
            }
            p2cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(q2c q2cVar) {
        if (q2cVar != null) {
            ArrayList arrayList = q2cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - q2cVar.c;
            StringBuilder sb = new StringBuilder(q2cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((p2c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            zf4.b(sb.toString());
        }
    }

    public static void c(q2c q2cVar, String str) {
        if (q2cVar != null) {
            q2cVar.d.add(new p2c(q2cVar, str));
        }
    }

    public static p2c d(q2c q2cVar, String str) {
        if (q2cVar != null) {
            p2c p2cVar = new p2c(q2cVar, str);
            q2cVar.d.add(p2cVar);
            return p2cVar;
        }
        return null;
    }
}
