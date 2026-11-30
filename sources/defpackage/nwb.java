package defpackage;

import java.util.ArrayList;
public final class nwb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public nwb(String str) {
        this.b = str;
    }

    public static void a(mwb mwbVar) {
        if (mwbVar != null) {
            if (mwbVar.b < 0) {
                nwb nwbVar = mwbVar.e;
                int i = nwbVar.a;
                nwbVar.a = i - 1;
                mwbVar.d = i;
            }
            mwbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(nwb nwbVar) {
        if (nwbVar != null) {
            ArrayList arrayList = nwbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - nwbVar.c;
            StringBuilder sb = new StringBuilder(nwbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((mwb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ed4.b(sb.toString());
        }
    }

    public static void c(nwb nwbVar, String str) {
        if (nwbVar != null) {
            nwbVar.d.add(new mwb(nwbVar, str));
        }
    }

    public static mwb d(nwb nwbVar, String str) {
        if (nwbVar != null) {
            mwb mwbVar = new mwb(nwbVar, str);
            nwbVar.d.add(mwbVar);
            return mwbVar;
        }
        return null;
    }
}
