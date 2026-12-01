package defpackage;

import java.util.ArrayList;
public final class l0a implements Runnable {
    public final byte a = 1;
    public final r0a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public l0a(r0a r0aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = r0aVar;
        this.c = str;
        this.d = arrayList;
        this.e = arrayList2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        String str = this.c;
        r0a r0aVar = this.b;
        switch (b) {
            case 0:
                int i = r0aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = ud4.C(((z77) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        z77 z77Var = new z77(i, ((z77) arrayList2.get(i2)).k, false, false);
                        z77Var.z0 = ((z77) arrayList2.get(i2)).z0;
                        z77Var.J5(r0aVar.L, true);
                        arrayList3.add(z77Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = ud4.C(((z77) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        z77 z77Var2 = new z77(i, ((z77) arrayList.get(i3)).k, false, false);
                        z77Var2.z0 = ((z77) arrayList.get(i3)).z0;
                        z77Var2.J5(r0aVar.L, true);
                        arrayList4.add(z77Var2);
                    }
                }
                gl.d3(new l0a(r0aVar, str, arrayList3, arrayList4));
                return;
            default:
                w7b w7bVar = r0aVar.a;
                if (str.equals(r0aVar.M)) {
                    if (r0aVar.r == 0) {
                        r0aVar.O.b(0);
                    }
                    r0aVar.e(arrayList2, arrayList, true);
                    if (r0aVar.r == 0) {
                        w7bVar.e(false, true);
                        t96 t96Var = w7bVar.e;
                        w7bVar.d.setText(ue6.M0(2131745520, null));
                        t96Var.setVisibility(0);
                        t96Var.setText(ue6.M0(2131745527, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public l0a(r0a r0aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = r0aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
