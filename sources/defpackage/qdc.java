package defpackage;

import java.util.ArrayList;
public final class qdc {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public qdc(String str) {
        this.b = str;
    }

    public static void a(pdc pdcVar) {
        if (pdcVar != null) {
            if (pdcVar.b < 0) {
                qdc qdcVar = pdcVar.e;
                int i = qdcVar.a;
                qdcVar.a = i - 1;
                pdcVar.d = i;
            }
            pdcVar.b = System.currentTimeMillis();
        }
    }

    public static void b(qdc qdcVar) {
        if (qdcVar != null) {
            ArrayList arrayList = qdcVar.d;
            long currentTimeMillis = System.currentTimeMillis() - qdcVar.c;
            StringBuilder sb = new StringBuilder(qdcVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((pdc) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            tk4.b(sb.toString());
        }
    }

    public static void c(qdc qdcVar, String str) {
        if (qdcVar != null) {
            qdcVar.d.add(new pdc(qdcVar, str));
        }
    }

    public static pdc d(qdc qdcVar, String str) {
        if (qdcVar != null) {
            pdc pdcVar = new pdc(qdcVar, str);
            qdcVar.d.add(pdcVar);
            return pdcVar;
        }
        return null;
    }
}
