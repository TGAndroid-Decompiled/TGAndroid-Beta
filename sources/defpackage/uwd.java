package defpackage;

import java.util.ArrayList;
public final class uwd {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public uwd(String str) {
        this.b = str;
    }

    public static void a(twd twdVar) {
        if (twdVar != null) {
            if (twdVar.b < 0) {
                uwd uwdVar = twdVar.e;
                int i = uwdVar.a;
                uwdVar.a = i - 1;
                twdVar.d = i;
            }
            twdVar.b = System.currentTimeMillis();
        }
    }

    public static void b(uwd uwdVar) {
        if (uwdVar != null) {
            ArrayList arrayList = uwdVar.d;
            long currentTimeMillis = System.currentTimeMillis() - uwdVar.c;
            StringBuilder sb = new StringBuilder(uwdVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((twd) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            mk4.b(sb.toString());
        }
    }

    public static void c(uwd uwdVar, String str) {
        if (uwdVar != null) {
            uwdVar.d.add(new twd(uwdVar, str));
        }
    }

    public static twd d(uwd uwdVar, String str) {
        if (uwdVar != null) {
            twd twdVar = new twd(uwdVar, str);
            uwdVar.d.add(twdVar);
            return twdVar;
        }
        return null;
    }
}
