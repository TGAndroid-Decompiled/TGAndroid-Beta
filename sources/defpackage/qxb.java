package defpackage;

import java.util.ArrayList;
public final class qxb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public qxb(String str) {
        this.b = str;
    }

    public static void a(pxb pxbVar) {
        if (pxbVar != null) {
            if (pxbVar.b < 0) {
                qxb qxbVar = pxbVar.e;
                int i = qxbVar.a;
                qxbVar.a = i - 1;
                pxbVar.d = i;
            }
            pxbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(qxb qxbVar) {
        if (qxbVar != null) {
            ArrayList arrayList = qxbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - qxbVar.c;
            StringBuilder sb = new StringBuilder(qxbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((pxb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            zd4.b(sb.toString());
        }
    }

    public static void c(qxb qxbVar, String str) {
        if (qxbVar != null) {
            qxbVar.d.add(new pxb(qxbVar, str));
        }
    }

    public static pxb d(qxb qxbVar, String str) {
        if (qxbVar != null) {
            pxb pxbVar = new pxb(qxbVar, str);
            qxbVar.d.add(pxbVar);
            return pxbVar;
        }
        return null;
    }
}
