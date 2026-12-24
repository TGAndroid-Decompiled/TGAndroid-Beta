package defpackage;

import java.util.ArrayList;
public final class pub extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final oub a = new jq6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public pub(ArrayList arrayList, ArrayList arrayList2) {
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
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final void g(pw5 pw5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? jq6Var = new jq6();
        ?? r3 = this.a;
        r3.b(jq6Var);
        ?? jq6Var2 = new jq6();
        jq6Var.b(jq6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? jq6Var3 = new jq6();
            if (i < arrayList.size()) {
                jq6Var3.h = (vub) arrayList.get(i);
            }
            pw5Var.a(str2.trim(), jq6Var3);
            jq6Var3.g = true;
            jq6Var2.b(jq6Var3);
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
            ?? jq6Var4 = new jq6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? jq6Var5 = new jq6();
                if (i4 < arrayList.size()) {
                    jq6Var5.h = (vub) arrayList.get(i4);
                }
                pw5Var.a(str.trim(), jq6Var5);
                jq6Var4.b(jq6Var5);
            }
            if (r4 == 0) {
                r4 = new jq6();
                r3.b(r4);
            }
            r4.b(jq6Var4);
            r4 = r4;
        }
    }

    @Override
    public final an2 h(ps3 ps3Var) {
        if (ps3Var.a.toString().contains("|")) {
            return an2.a(ps3Var.b);
        }
        return null;
    }
}
