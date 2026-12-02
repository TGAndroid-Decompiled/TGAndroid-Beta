package defpackage;

import java.util.ArrayList;
public final class e1a implements Runnable {
    public final byte a = 1;
    public final l1a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public e1a(l1a l1aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = l1aVar;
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
        l1a l1aVar = this.b;
        switch (b) {
            case 0:
                int i = l1aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = qe4.C(((t87) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        t87 t87Var = new t87(i, ((t87) arrayList2.get(i2)).k, false, false);
                        t87Var.z0 = ((t87) arrayList2.get(i2)).z0;
                        t87Var.K5(l1aVar.L, true);
                        arrayList3.add(t87Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = qe4.C(((t87) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        t87 t87Var2 = new t87(i, ((t87) arrayList.get(i3)).k, false, false);
                        t87Var2.z0 = ((t87) arrayList.get(i3)).z0;
                        t87Var2.K5(l1aVar.L, true);
                        arrayList4.add(t87Var2);
                    }
                }
                ol.d3(new e1a(l1aVar, str, arrayList3, arrayList4));
                return;
            default:
                t8b t8bVar = l1aVar.a;
                if (str.equals(l1aVar.M)) {
                    if (l1aVar.r == 0) {
                        l1aVar.O.b(0);
                    }
                    l1aVar.e(arrayList2, arrayList, true);
                    if (l1aVar.r == 0) {
                        t8bVar.e(false, true);
                        na6 na6Var = t8bVar.e;
                        t8bVar.d.setText(pf6.M0(2131745515, null));
                        na6Var.setVisibility(0);
                        na6Var.setText(pf6.M0(2131745522, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public e1a(l1a l1aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = l1aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
