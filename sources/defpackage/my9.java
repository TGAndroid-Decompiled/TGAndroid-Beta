package defpackage;

import java.util.ArrayList;
public final class my9 implements Runnable {
    public final byte a = 1;
    public final sy9 b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public my9(sy9 sy9Var, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = sy9Var;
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
        sy9 sy9Var = this.b;
        switch (b) {
            case 0:
                int i = sy9Var.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String B = ad4.B(((s67) arrayList2.get(i2)).F0());
                    if (B != null && B.toLowerCase().contains(str)) {
                        s67 s67Var = new s67(i, ((s67) arrayList2.get(i2)).k, false, false);
                        s67Var.z0 = ((s67) arrayList2.get(i2)).z0;
                        s67Var.J5(sy9Var.L, true);
                        arrayList3.add(s67Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String B2 = ad4.B(((s67) arrayList.get(i3)).F0());
                    if (B2 != null && B2.toLowerCase().contains(str)) {
                        s67 s67Var2 = new s67(i, ((s67) arrayList.get(i3)).k, false, false);
                        s67Var2.z0 = ((s67) arrayList.get(i3)).z0;
                        s67Var2.J5(sy9Var.L, true);
                        arrayList4.add(s67Var2);
                    }
                }
                hm.c3(new my9(sy9Var, str, arrayList3, arrayList4));
                return;
            default:
                v5b v5bVar = sy9Var.a;
                if (str.equals(sy9Var.M)) {
                    if (sy9Var.r == 0) {
                        sy9Var.O.b(0);
                    }
                    sy9Var.e(arrayList2, arrayList, true);
                    if (sy9Var.r == 0) {
                        v5bVar.e(false, true);
                        n86 n86Var = v5bVar.e;
                        v5bVar.d.setText(nd6.M0(2131745496, null));
                        n86Var.setVisibility(0);
                        n86Var.setText(nd6.M0(2131745503, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public my9(sy9 sy9Var, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = sy9Var;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
