package defpackage;

import java.util.ArrayList;
public final class k0c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final j0c a = new bv6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public k0c(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hm0 e() {
        return this.a;
    }

    @Override
    public final void g(a16 a16Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? bv6Var = new bv6();
        ?? r3 = this.a;
        r3.b(bv6Var);
        ?? bv6Var2 = new bv6();
        bv6Var.b(bv6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? bv6Var3 = new bv6();
            if (i < arrayList.size()) {
                bv6Var3.h = (q0c) arrayList.get(i);
            }
            a16Var.a(str2.trim(), bv6Var3);
            bv6Var3.g = true;
            bv6Var2.b(bv6Var3);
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
            ?? bv6Var4 = new bv6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? bv6Var5 = new bv6();
                if (i4 < arrayList.size()) {
                    bv6Var5.h = (q0c) arrayList.get(i4);
                }
                a16Var.a(str.trim(), bv6Var5);
                bv6Var4.b(bv6Var5);
            }
            if (r4 == 0) {
                r4 = new bv6();
                r3.b(r4);
            }
            r4.b(bv6Var4);
            r4 = r4;
        }
    }

    @Override
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.a.toString().contains("|")) {
            return fo2.a(bv3Var.b);
        }
        return null;
    }
}
