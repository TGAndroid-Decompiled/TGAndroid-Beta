package defpackage;

import java.util.ArrayList;
public final class ide extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final hde a = new wp6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public ide(ArrayList arrayList, ArrayList arrayList2) {
        this.c = arrayList;
        this.d = arrayList2;
    }

    public static ArrayList i(CharSequence charSequence) {
        String trim = charSequence.toString().trim();
        if (trim.startsWith("|")) {
            trim = trim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < trim.length()) {
            char charAt = trim.charAt(i);
            if (charAt != '\\') {
                if (charAt != '|') {
                    sb.append(charAt);
                } else {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            } else {
                int i2 = i + 1;
                if (i2 < trim.length() && trim.charAt(i2) == '|') {
                    sb.append('|');
                    i = i2;
                } else {
                    sb.append('\\');
                }
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final void g(jw5 jw5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? wp6Var = new wp6();
        ?? r3 = this.a;
        r3.b(wp6Var);
        ?? wp6Var2 = new wp6();
        wp6Var.b(wp6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? wp6Var3 = new wp6();
            if (i < arrayList.size()) {
                wp6Var3.h = (ode) arrayList.get(i);
            }
            jw5Var.a(str2.trim(), wp6Var3);
            wp6Var3.g = true;
            wp6Var2.b(wp6Var3);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        ?? r4 = 0;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            ?? wp6Var4 = new wp6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? wp6Var5 = new wp6();
                if (i4 < arrayList.size()) {
                    wp6Var5.h = (ode) arrayList.get(i4);
                }
                jw5Var.a(str.trim(), wp6Var5);
                wp6Var4.b(wp6Var5);
            }
            if (r4 == 0) {
                r4 = new wp6();
                r3.b(r4);
            }
            r4.b(wp6Var4);
            r4 = r4;
        }
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.a.toString().contains("|")) {
            return km2.a(bt3Var.b);
        }
        return null;
    }
}
