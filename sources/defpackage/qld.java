package defpackage;

import java.util.ArrayList;
public final class qld extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final pld a = new ew6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public qld(ArrayList arrayList, ArrayList arrayList2) {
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
    public final en0 e() {
        return this.a;
    }

    @Override
    public final void g(z16 z16Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? ew6Var = new ew6();
        ?? r3 = this.a;
        r3.b(ew6Var);
        ?? ew6Var2 = new ew6();
        ew6Var.b(ew6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? ew6Var3 = new ew6();
            if (i < arrayList.size()) {
                ew6Var3.h = (wld) arrayList.get(i);
            }
            z16Var.a(str2.trim(), ew6Var3);
            ew6Var3.g = true;
            ew6Var2.b(ew6Var3);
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
            ?? ew6Var4 = new ew6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? ew6Var5 = new ew6();
                if (i4 < arrayList.size()) {
                    ew6Var5.h = (wld) arrayList.get(i4);
                }
                z16Var.a(str.trim(), ew6Var5);
                ew6Var4.b(ew6Var5);
            }
            if (r4 == 0) {
                r4 = new ew6();
                r3.b(r4);
            }
            r4.b(ew6Var4);
            r4 = r4;
        }
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        if (cw3Var.a.toString().contains("|")) {
            return zo2.a(cw3Var.b);
        }
        return null;
    }
}
