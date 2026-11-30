package defpackage;

import java.util.ArrayList;
public final class qkb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final pkb a = new dk6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public qkb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hk0 e() {
        return this.a;
    }

    @Override
    public final void g(sq5 sq5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? dk6Var = new dk6();
        ?? r3 = this.a;
        r3.b(dk6Var);
        ?? dk6Var2 = new dk6();
        dk6Var.b(dk6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? dk6Var3 = new dk6();
            if (i < arrayList.size()) {
                dk6Var3.h = (vkb) arrayList.get(i);
            }
            sq5Var.a(str2.trim(), dk6Var3);
            dk6Var3.g = true;
            dk6Var2.b(dk6Var3);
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
            ?? dk6Var4 = new dk6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? dk6Var5 = new dk6();
                if (i4 < arrayList.size()) {
                    dk6Var5.h = (vkb) arrayList.get(i4);
                }
                sq5Var.a(str.trim(), dk6Var5);
                dk6Var4.b(dk6Var5);
            }
            if (r4 == 0) {
                r4 = new dk6();
                r3.b(r4);
            }
            r4.b(dk6Var4);
            r4 = r4;
        }
    }

    @Override
    public final zk2 h(wp3 wp3Var) {
        if (wp3Var.a.toString().contains("|")) {
            return zk2.a(wp3Var.b);
        }
        return null;
    }
}
