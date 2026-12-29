package defpackage;

import java.util.ArrayList;
public final class ege extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final dge a = new rq6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public ege(ArrayList arrayList, ArrayList arrayList2) {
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
    public final im0 e() {
        return this.a;
    }

    @Override
    public final void g(lw5 lw5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? rq6Var = new rq6();
        ?? r3 = this.a;
        r3.b(rq6Var);
        ?? rq6Var2 = new rq6();
        rq6Var.b(rq6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? rq6Var3 = new rq6();
            if (i < arrayList.size()) {
                rq6Var3.h = (kge) arrayList.get(i);
            }
            lw5Var.a(str2.trim(), rq6Var3);
            rq6Var3.g = true;
            rq6Var2.b(rq6Var3);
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
            ?? rq6Var4 = new rq6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? rq6Var5 = new rq6();
                if (i4 < arrayList.size()) {
                    rq6Var5.h = (kge) arrayList.get(i4);
                }
                lw5Var.a(str.trim(), rq6Var5);
                rq6Var4.b(rq6Var5);
            }
            if (r4 == 0) {
                r4 = new rq6();
                r3.b(r4);
            }
            r4.b(rq6Var4);
            r4 = r4;
        }
    }

    @Override
    public final lm2 h(ct3 ct3Var) {
        if (ct3Var.a.toString().contains("|")) {
            return lm2.a(ct3Var.b);
        }
        return null;
    }
}
