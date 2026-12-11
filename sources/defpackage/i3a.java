package defpackage;

import java.util.ArrayList;
public final class i3a implements Runnable {
    public final byte a = 1;
    public final p3a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public i3a(p3a p3aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = p3aVar;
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
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                int i = p3aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = gf4.C(((ca7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        ca7 ca7Var = new ca7(i, ((ca7) arrayList2.get(i2)).k, false, false);
                        ca7Var.z0 = ((ca7) arrayList2.get(i2)).z0;
                        ca7Var.M5(p3aVar.L, true);
                        arrayList3.add(ca7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = gf4.C(((ca7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        ca7 ca7Var2 = new ca7(i, ((ca7) arrayList.get(i3)).k, false, false);
                        ca7Var2.z0 = ((ca7) arrayList.get(i3)).z0;
                        ca7Var2.M5(p3aVar.L, true);
                        arrayList4.add(ca7Var2);
                    }
                }
                am.f3(new i3a(p3aVar, str, arrayList3, arrayList4));
                return;
            default:
                gbb gbbVar = p3aVar.a;
                if (str.equals(p3aVar.M)) {
                    if (p3aVar.r == 0) {
                        p3aVar.O.b(0);
                    }
                    p3aVar.e(arrayList2, arrayList, true);
                    if (p3aVar.r == 0) {
                        gbbVar.e(false, true);
                        hc6 hc6Var = gbbVar.e;
                        gbbVar.d.setText(jh6.M0(2131745456, null));
                        hc6Var.setVisibility(0);
                        hc6Var.setText(jh6.M0(2131745463, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public i3a(p3a p3aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = p3aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
