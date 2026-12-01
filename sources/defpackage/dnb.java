package defpackage;

import java.util.ArrayList;
public final class dnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final cnb a = new fm6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public dnb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final sk0 e() {
        return this.a;
    }

    @Override
    public final void g(ts5 ts5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? fm6Var = new fm6();
        ?? r3 = this.a;
        r3.b(fm6Var);
        ?? fm6Var2 = new fm6();
        fm6Var.b(fm6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? fm6Var3 = new fm6();
            if (i < arrayList.size()) {
                fm6Var3.h = (jnb) arrayList.get(i);
            }
            ts5Var.a(str2.trim(), fm6Var3);
            fm6Var3.g = true;
            fm6Var2.b(fm6Var3);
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
            ?? fm6Var4 = new fm6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? fm6Var5 = new fm6();
                if (i4 < arrayList.size()) {
                    fm6Var5.h = (jnb) arrayList.get(i4);
                }
                ts5Var.a(str.trim(), fm6Var5);
                fm6Var4.b(fm6Var5);
            }
            if (r4 == 0) {
                r4 = new fm6();
                r3.b(r4);
            }
            r4.b(fm6Var4);
            r4 = r4;
        }
    }

    @Override
    public final tl2 h(uq3 uq3Var) {
        if (uq3Var.a.toString().contains("|")) {
            return tl2.a(uq3Var.b);
        }
        return null;
    }
}
