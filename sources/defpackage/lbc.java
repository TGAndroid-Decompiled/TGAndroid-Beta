package defpackage;

import java.util.ArrayList;
public final class lbc {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public lbc(String str) {
        this.b = str;
    }

    public static void a(kbc kbcVar) {
        if (kbcVar != null) {
            if (kbcVar.b < 0) {
                lbc lbcVar = kbcVar.e;
                int i = lbcVar.a;
                lbcVar.a = i - 1;
                kbcVar.d = i;
            }
            kbcVar.b = System.currentTimeMillis();
        }
    }

    public static void b(lbc lbcVar) {
        if (lbcVar != null) {
            ArrayList arrayList = lbcVar.d;
            long currentTimeMillis = System.currentTimeMillis() - lbcVar.c;
            StringBuilder sb = new StringBuilder(lbcVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((kbc) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            pj4.b(sb.toString());
        }
    }

    public static void c(lbc lbcVar, String str) {
        if (lbcVar != null) {
            lbcVar.d.add(new kbc(lbcVar, str));
        }
    }

    public static kbc d(lbc lbcVar, String str) {
        if (lbcVar != null) {
            kbc kbcVar = new kbc(lbcVar, str);
            lbcVar.d.add(kbcVar);
            return kbcVar;
        }
        return null;
    }
}
