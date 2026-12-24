package defpackage;

import java.util.ArrayList;
public final class l2c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final k2c a = new lw6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public l2c(ArrayList arrayList, ArrayList arrayList2) {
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
    public final in0 e() {
        return this.a;
    }

    @Override
    public final void g(h26 h26Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? lw6Var = new lw6();
        ?? r3 = this.a;
        r3.b(lw6Var);
        ?? lw6Var2 = new lw6();
        lw6Var.b(lw6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? lw6Var3 = new lw6();
            if (i < arrayList.size()) {
                lw6Var3.h = (r2c) arrayList.get(i);
            }
            h26Var.a(str2.trim(), lw6Var3);
            lw6Var3.g = true;
            lw6Var2.b(lw6Var3);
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
            ?? lw6Var4 = new lw6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? lw6Var5 = new lw6();
                if (i4 < arrayList.size()) {
                    lw6Var5.h = (r2c) arrayList.get(i4);
                }
                h26Var.a(str.trim(), lw6Var5);
                lw6Var4.b(lw6Var5);
            }
            if (r4 == 0) {
                r4 = new lw6();
                r3.b(r4);
            }
            r4.b(lw6Var4);
            r4 = r4;
        }
    }

    @Override
    public final hp2 h(iw3 iw3Var) {
        if (iw3Var.a.toString().contains("|")) {
            return hp2.a(iw3Var.b);
        }
        return null;
    }
}
