package defpackage;

import java.util.ArrayList;
public final class lz9 implements Runnable {
    public final byte a = 1;
    public final rz9 b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public lz9(rz9 rz9Var, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = rz9Var;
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
        rz9 rz9Var = this.b;
        switch (b) {
            case 0:
                int i = rz9Var.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = zc4.C(((a77) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        a77 a77Var = new a77(i, ((a77) arrayList2.get(i2)).k, false, false);
                        a77Var.z0 = ((a77) arrayList2.get(i2)).z0;
                        a77Var.J5(rz9Var.L, true);
                        arrayList3.add(a77Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = zc4.C(((a77) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        a77 a77Var2 = new a77(i, ((a77) arrayList.get(i3)).k, false, false);
                        a77Var2.z0 = ((a77) arrayList.get(i3)).z0;
                        a77Var2.J5(rz9Var.L, true);
                        arrayList4.add(a77Var2);
                    }
                }
                hl.d3(new lz9(rz9Var, str, arrayList3, arrayList4));
                return;
            default:
                u6b u6bVar = rz9Var.a;
                if (str.equals(rz9Var.M)) {
                    if (rz9Var.r == 0) {
                        rz9Var.O.b(0);
                    }
                    rz9Var.e(arrayList2, arrayList, true);
                    if (rz9Var.r == 0) {
                        u6bVar.e(false, true);
                        v86 v86Var = u6bVar.e;
                        u6bVar.d.setText(xd6.M0(2131745520, null));
                        v86Var.setVisibility(0);
                        v86Var.setText(xd6.M0(2131745527, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lz9(rz9 rz9Var, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = rz9Var;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
