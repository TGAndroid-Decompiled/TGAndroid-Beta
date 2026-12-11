package defpackage;

import java.util.ArrayList;
public final class kqb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final jqb a = new uo6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public kqb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(fv5 fv5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? uo6Var = new uo6();
        ?? r3 = this.a;
        r3.b(uo6Var);
        ?? uo6Var2 = new uo6();
        uo6Var.b(uo6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? uo6Var3 = new uo6();
            if (i < arrayList.size()) {
                uo6Var3.h = (qqb) arrayList.get(i);
            }
            fv5Var.a(str2.trim(), uo6Var3);
            uo6Var3.g = true;
            uo6Var2.b(uo6Var3);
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
            ?? uo6Var4 = new uo6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? uo6Var5 = new uo6();
                if (i4 < arrayList.size()) {
                    uo6Var5.h = (qqb) arrayList.get(i4);
                }
                fv5Var.a(str.trim(), uo6Var5);
                uo6Var4.b(uo6Var5);
            }
            if (r4 == 0) {
                r4 = new uo6();
                r3.b(r4);
            }
            r4.b(uo6Var4);
            r4 = r4;
        }
    }

    @Override
    public final qm2 h(vr3 vr3Var) {
        if (vr3Var.a.toString().contains("|")) {
            return qm2.a(vr3Var.b);
        }
        return null;
    }
}
