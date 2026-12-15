package defpackage;

import java.util.ArrayList;
public final class o4a implements Runnable {
    public final byte a = 1;
    public final u4a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public o4a(u4a u4aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = u4aVar;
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
        u4a u4aVar = this.b;
        switch (b) {
            case 0:
                int i = u4aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = uf4.C(((xa7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        xa7 xa7Var = new xa7(i, ((xa7) arrayList2.get(i2)).k, false, false);
                        xa7Var.z0 = ((xa7) arrayList2.get(i2)).z0;
                        xa7Var.O5(u4aVar.L, true);
                        arrayList3.add(xa7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = uf4.C(((xa7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        xa7 xa7Var2 = new xa7(i, ((xa7) arrayList.get(i3)).k, false, false);
                        xa7Var2.z0 = ((xa7) arrayList.get(i3)).z0;
                        xa7Var2.O5(u4aVar.L, true);
                        arrayList4.add(xa7Var2);
                    }
                }
                bm.f3(new o4a(u4aVar, str, arrayList3, arrayList4));
                return;
            default:
                tcb tcbVar = u4aVar.a;
                if (str.equals(u4aVar.M)) {
                    if (u4aVar.r == 0) {
                        u4aVar.O.b(0);
                    }
                    u4aVar.e(arrayList2, arrayList, true);
                    if (u4aVar.r == 0) {
                        tcbVar.e(false, true);
                        dd6 dd6Var = tcbVar.e;
                        tcbVar.d.setText(fi6.M0(2131745440, null));
                        dd6Var.setVisibility(0);
                        dd6Var.setText(fi6.M0(2131745447, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public o4a(u4a u4aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = u4aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
