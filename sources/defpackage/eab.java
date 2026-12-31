package defpackage;

import java.util.TreeMap;
public final class eab implements pe6 {
    public final int a;
    public final String b;
    public final pab c;
    public final String d;
    public final int e;
    public final String f;
    public final qab g;

    public eab(qab qabVar, int i, String str, pab pabVar, String str2, int i2, String str3) {
        this.g = qabVar;
        this.a = i;
        this.b = str;
        this.c = pabVar;
        this.d = str2;
        this.e = i2;
        this.f = str3;
    }

    @Override
    public final void a(String str) {
        String str2;
        qab qabVar = this.g;
        if (this.a == qabVar.P && !qabVar.i) {
            qabVar.Q = false;
            qabVar.O = null;
            String str3 = this.b;
            if (str == null) {
                str2 = str3;
            } else {
                str2 = ye6.g(str, false, null).text;
            }
            if (str2 != null) {
                str3 = str2;
            }
            pab pabVar = this.c;
            pabVar.a.put(this.d, str3.replace('\n', ' ').trim());
            TreeMap treeMap = qabVar.t;
            int i = this.e;
            gab gabVar = (gab) treeMap.get(Integer.valueOf(i));
            if (gabVar != null) {
                qabVar.b(i, gabVar, pabVar);
            }
            if (this.f.equals(qabVar.L)) {
                qabVar.t();
            }
            qabVar.r();
        }
    }

    @Override
    public final void b(String str) {
    }
}
