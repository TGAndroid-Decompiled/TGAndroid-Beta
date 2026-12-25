package defpackage;

import java.util.ArrayList;
public final class f1c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final e1c a = new iw6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public f1c(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hn0 e() {
        return this.a;
    }

    @Override
    public final void g(d26 d26Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? iw6Var = new iw6();
        ?? r3 = this.a;
        r3.b(iw6Var);
        ?? iw6Var2 = new iw6();
        iw6Var.b(iw6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? iw6Var3 = new iw6();
            if (i < arrayList.size()) {
                iw6Var3.h = (l1c) arrayList.get(i);
            }
            d26Var.a(str2.trim(), iw6Var3);
            iw6Var3.g = true;
            iw6Var2.b(iw6Var3);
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
            ?? iw6Var4 = new iw6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? iw6Var5 = new iw6();
                if (i4 < arrayList.size()) {
                    iw6Var5.h = (l1c) arrayList.get(i4);
                }
                d26Var.a(str.trim(), iw6Var5);
                iw6Var4.b(iw6Var5);
            }
            if (r4 == 0) {
                r4 = new iw6();
                r3.b(r4);
            }
            r4.b(iw6Var4);
            r4 = r4;
        }
    }

    @Override
    public final fp2 h(gw3 gw3Var) {
        if (gw3Var.a.toString().contains("|")) {
            return fp2.a(gw3Var.b);
        }
        return null;
    }
}
