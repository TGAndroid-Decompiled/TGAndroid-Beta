package defpackage;

import java.util.TreeMap;
public final class ihb implements di6 {
    public final int a;
    public final String b;
    public final thb c;
    public final String d;
    public final int e;
    public final String f;
    public final uhb g;

    public ihb(uhb uhbVar, int i, String str, thb thbVar, String str2, int i2, String str3) {
        this.g = uhbVar;
        this.a = i;
        this.b = str;
        this.c = thbVar;
        this.d = str2;
        this.e = i2;
        this.f = str3;
    }

    @Override
    public final void a(String str) {
        String str2;
        uhb uhbVar = this.g;
        if (this.a == uhbVar.P && !uhbVar.i) {
            uhbVar.Q = false;
            uhbVar.O = null;
            String str3 = this.b;
            if (str == null) {
                str2 = str3;
            } else {
                str2 = mi6.g(str, false, null).text;
            }
            if (str2 != null) {
                str3 = str2;
            }
            thb thbVar = this.c;
            thbVar.a.put(this.d, str3.replace('\n', ' ').trim());
            TreeMap treeMap = uhbVar.t;
            int i = this.e;
            khb khbVar = (khb) treeMap.get(Integer.valueOf(i));
            if (khbVar != null) {
                uhbVar.b(i, khbVar, thbVar);
            }
            if (this.f.equals(uhbVar.L)) {
                uhbVar.t();
            }
            uhbVar.r();
        }
    }

    @Override
    public final void b(String str) {
    }
}
