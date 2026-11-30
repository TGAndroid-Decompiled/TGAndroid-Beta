package defpackage;

import java.util.ArrayList;
public final class gvb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public gvb(String str) {
        this.b = str;
    }

    public static void a(fvb fvbVar) {
        if (fvbVar != null) {
            if (fvbVar.b < 0) {
                gvb gvbVar = fvbVar.e;
                int i = gvbVar.a;
                gvbVar.a = i - 1;
                fvbVar.d = i;
            }
            fvbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(gvb gvbVar) {
        if (gvbVar != null) {
            ArrayList arrayList = gvbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - gvbVar.c;
            StringBuilder sb = new StringBuilder(gvbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((fvb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            yc4.b(sb.toString());
        }
    }

    public static void c(gvb gvbVar, String str) {
        if (gvbVar != null) {
            gvbVar.d.add(new fvb(gvbVar, str));
        }
    }

    public static fvb d(gvb gvbVar, String str) {
        if (gvbVar != null) {
            fvb fvbVar = new fvb(gvbVar, str);
            gvbVar.d.add(fvbVar);
            return fvbVar;
        }
        return null;
    }
}
