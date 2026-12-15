package defpackage;

import java.util.ArrayList;
public final class jsb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final isb a = new up6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public jsb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final void g(fw5 fw5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? up6Var = new up6();
        ?? r3 = this.a;
        r3.b(up6Var);
        ?? up6Var2 = new up6();
        up6Var.b(up6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? up6Var3 = new up6();
            if (i < arrayList.size()) {
                up6Var3.h = (psb) arrayList.get(i);
            }
            fw5Var.a(str2.trim(), up6Var3);
            up6Var3.g = true;
            up6Var2.b(up6Var3);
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
            ?? up6Var4 = new up6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? up6Var5 = new up6();
                if (i4 < arrayList.size()) {
                    up6Var5.h = (psb) arrayList.get(i4);
                }
                fw5Var.a(str.trim(), up6Var5);
                up6Var4.b(up6Var5);
            }
            if (r4 == 0) {
                r4 = new up6();
                r3.b(r4);
            }
            r4.b(up6Var4);
            r4 = r4;
        }
    }

    @Override
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.a.toString().contains("|")) {
            return cn2.a(ms3Var.b);
        }
        return null;
    }
}
