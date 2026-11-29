package defpackage;

import java.util.ArrayList;
public final class svb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public svb(String str) {
        this.b = str;
    }

    public static void a(rvb rvbVar) {
        if (rvbVar != null) {
            if (rvbVar.b < 0) {
                svb svbVar = rvbVar.e;
                int i = svbVar.a;
                svbVar.a = i - 1;
                rvbVar.d = i;
            }
            rvbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(svb svbVar) {
        if (svbVar != null) {
            ArrayList arrayList = svbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - svbVar.c;
            StringBuilder sb = new StringBuilder(svbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((rvb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            fd4.b(sb.toString());
        }
    }

    public static void c(svb svbVar, String str) {
        if (svbVar != null) {
            svbVar.d.add(new rvb(svbVar, str));
        }
    }

    public static rvb d(svb svbVar, String str) {
        if (svbVar != null) {
            rvb rvbVar = new rvb(svbVar, str);
            svbVar.d.add(rvbVar);
            return rvbVar;
        }
        return null;
    }
}
