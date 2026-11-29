package defpackage;

import java.util.ArrayList;
public final class blb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final alb a = new yk6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public blb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hl0 e() {
        return this.a;
    }

    @Override
    public final void g(or5 or5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? yk6Var = new yk6();
        ?? r3 = this.a;
        r3.b(yk6Var);
        ?? yk6Var2 = new yk6();
        yk6Var.b(yk6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? yk6Var3 = new yk6();
            if (i < arrayList.size()) {
                yk6Var3.h = (glb) arrayList.get(i);
            }
            or5Var.a(str2.trim(), yk6Var3);
            yk6Var3.g = true;
            yk6Var2.b(yk6Var3);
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
            ?? yk6Var4 = new yk6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? yk6Var5 = new yk6();
                if (i4 < arrayList.size()) {
                    yk6Var5.h = (glb) arrayList.get(i4);
                }
                or5Var.a(str.trim(), yk6Var5);
                yk6Var4.b(yk6Var5);
            }
            if (r4 == 0) {
                r4 = new yk6();
                r3.b(r4);
            }
            r4.b(yk6Var4);
            r4 = r4;
        }
    }

    @Override
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.a.toString().contains("|")) {
            return xl2.a(tq3Var.b);
        }
        return null;
    }
}
