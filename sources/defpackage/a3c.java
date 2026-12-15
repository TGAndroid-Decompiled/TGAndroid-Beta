package defpackage;

import java.util.ArrayList;
public final class a3c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public a3c(String str) {
        this.b = str;
    }

    public static void a(z2c z2cVar) {
        if (z2cVar != null) {
            if (z2cVar.b < 0) {
                a3c a3cVar = z2cVar.e;
                int i = a3cVar.a;
                a3cVar.a = i - 1;
                z2cVar.d = i;
            }
            z2cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(a3c a3cVar) {
        if (a3cVar != null) {
            ArrayList arrayList = a3cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - a3cVar.c;
            StringBuilder sb = new StringBuilder(a3cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((z2c) arrayList.get(i)).d;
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

    public static void c(a3c a3cVar, String str) {
        if (a3cVar != null) {
            a3cVar.d.add(new z2c(a3cVar, str));
        }
    }

    public static z2c d(a3c a3cVar, String str) {
        if (a3cVar != null) {
            z2c z2cVar = new z2c(a3cVar, str);
            a3cVar.d.add(z2cVar);
            return z2cVar;
        }
        return null;
    }
}
