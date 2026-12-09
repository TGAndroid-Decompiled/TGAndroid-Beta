package defpackage;

import java.util.ArrayList;
public final class r3a implements Runnable {
    public final byte a = 1;
    public final y3a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public r3a(y3a y3aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = y3aVar;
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
        y3a y3aVar = this.b;
        switch (b) {
            case 0:
                int i = y3aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = hf4.C(((pa7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        pa7 pa7Var = new pa7(i, ((pa7) arrayList2.get(i2)).k, false, false);
                        pa7Var.z0 = ((pa7) arrayList2.get(i2)).z0;
                        pa7Var.L5(y3aVar.L, true);
                        arrayList3.add(pa7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = hf4.C(((pa7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        pa7 pa7Var2 = new pa7(i, ((pa7) arrayList.get(i3)).k, false, false);
                        pa7Var2.z0 = ((pa7) arrayList.get(i3)).z0;
                        pa7Var2.L5(y3aVar.L, true);
                        arrayList4.add(pa7Var2);
                    }
                }
                bm.f3(new r3a(y3aVar, str, arrayList3, arrayList4));
                return;
            default:
                kbb kbbVar = y3aVar.a;
                if (str.equals(y3aVar.M)) {
                    if (y3aVar.r == 0) {
                        y3aVar.O.b(0);
                    }
                    y3aVar.e(arrayList2, arrayList, true);
                    if (y3aVar.r == 0) {
                        kbbVar.e(false, true);
                        ic6 ic6Var = kbbVar.e;
                        kbbVar.d.setText(kh6.M0(2131745464, null));
                        ic6Var.setVisibility(0);
                        ic6Var.setText(kh6.M0(2131745471, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public r3a(y3a y3aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = y3aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
