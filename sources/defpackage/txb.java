package defpackage;

import java.util.ArrayList;
public final class txb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public txb(String str) {
        this.b = str;
    }

    public static void a(sxb sxbVar) {
        if (sxbVar != null) {
            if (sxbVar.b < 0) {
                txb txbVar = sxbVar.e;
                int i = txbVar.a;
                txbVar.a = i - 1;
                sxbVar.d = i;
            }
            sxbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(txb txbVar) {
        if (txbVar != null) {
            ArrayList arrayList = txbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - txbVar.c;
            StringBuilder sb = new StringBuilder(txbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((sxb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ae4.b(sb.toString());
        }
    }

    public static void c(txb txbVar, String str) {
        if (txbVar != null) {
            txbVar.d.add(new sxb(txbVar, str));
        }
    }

    public static sxb d(txb txbVar, String str) {
        if (txbVar != null) {
            sxb sxbVar = new sxb(txbVar, str);
            txbVar.d.add(sxbVar);
            return sxbVar;
        }
        return null;
    }
}
