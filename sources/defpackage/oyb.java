package defpackage;

import java.util.ArrayList;
public final class oyb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public oyb(String str) {
        this.b = str;
    }

    public static void a(nyb nybVar) {
        if (nybVar != null) {
            if (nybVar.b < 0) {
                oyb oybVar = nybVar.e;
                int i = oybVar.a;
                oybVar.a = i - 1;
                nybVar.d = i;
            }
            nybVar.b = System.currentTimeMillis();
        }
    }

    public static void b(oyb oybVar) {
        if (oybVar != null) {
            ArrayList arrayList = oybVar.d;
            long currentTimeMillis = System.currentTimeMillis() - oybVar.c;
            StringBuilder sb = new StringBuilder(oybVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((nyb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ve4.b(sb.toString());
        }
    }

    public static void c(oyb oybVar, String str) {
        if (oybVar != null) {
            oybVar.d.add(new nyb(oybVar, str));
        }
    }

    public static nyb d(oyb oybVar, String str) {
        if (oybVar != null) {
            nyb nybVar = new nyb(oybVar, str);
            oybVar.d.add(nybVar);
            return nybVar;
        }
        return null;
    }
}
