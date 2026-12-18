package defpackage;

import java.util.ArrayList;
public final class kca implements Runnable {
    public final byte a = 1;
    public final rca b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public kca(rca rcaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = rcaVar;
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
        rca rcaVar = this.b;
        switch (b) {
            case 0:
                int i = rcaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = kj4.C(((ug7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        ug7 ug7Var = new ug7(i, ((ug7) arrayList2.get(i2)).k, false, false);
                        ug7Var.z0 = ((ug7) arrayList2.get(i2)).z0;
                        ug7Var.R5(rcaVar.O, true);
                        arrayList3.add(ug7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = kj4.C(((ug7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        ug7 ug7Var2 = new ug7(i, ((ug7) arrayList.get(i3)).k, false, false);
                        ug7Var2.z0 = ((ug7) arrayList.get(i3)).z0;
                        ug7Var2.R5(rcaVar.O, true);
                        arrayList4.add(ug7Var2);
                    }
                }
                cm.f3(new kca(rcaVar, str, arrayList3, arrayList4));
                return;
            default:
                rkb rkbVar = rcaVar.a;
                if (str.equals(rcaVar.P)) {
                    if (rcaVar.r == 0) {
                        rcaVar.R.b(0);
                    }
                    rcaVar.e(arrayList2, arrayList, true);
                    if (rcaVar.r == 0) {
                        rkbVar.e(false, true);
                        mi6 mi6Var = rkbVar.e;
                        rkbVar.d.setText(on6.M0(2131745404, null));
                        mi6Var.setVisibility(0);
                        mi6Var.setText(on6.M0(2131745411, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kca(rca rcaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = rcaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
