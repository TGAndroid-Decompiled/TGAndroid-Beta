package defpackage;

import java.util.ArrayList;
public final class gcc {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public gcc(String str) {
        this.b = str;
    }

    public static void a(fcc fccVar) {
        if (fccVar != null) {
            if (fccVar.b < 0) {
                gcc gccVar = fccVar.e;
                int i = gccVar.a;
                gccVar.a = i - 1;
                fccVar.d = i;
            }
            fccVar.b = System.currentTimeMillis();
        }
    }

    public static void b(gcc gccVar) {
        if (gccVar != null) {
            ArrayList arrayList = gccVar.d;
            long currentTimeMillis = System.currentTimeMillis() - gccVar.c;
            StringBuilder sb = new StringBuilder(gccVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((fcc) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            rk4.b(sb.toString());
        }
    }

    public static void c(gcc gccVar, String str) {
        if (gccVar != null) {
            gccVar.d.add(new fcc(gccVar, str));
        }
    }

    public static fcc d(gcc gccVar, String str) {
        if (gccVar != null) {
            fcc fccVar = new fcc(gccVar, str);
            gccVar.d.add(fccVar);
            return fccVar;
        }
        return null;
    }
}
