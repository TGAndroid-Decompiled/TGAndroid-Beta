package defpackage;

import java.util.ArrayList;
public final class s4a implements Runnable {
    public final byte a = 1;
    public final y4a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public s4a(y4a y4aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = y4aVar;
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
        y4a y4aVar = this.b;
        switch (b) {
            case 0:
                int i = y4aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = xf4.C(((bb7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        bb7 bb7Var = new bb7(i, ((bb7) arrayList2.get(i2)).k, false, false);
                        bb7Var.z0 = ((bb7) arrayList2.get(i2)).z0;
                        bb7Var.O5(y4aVar.L, true);
                        arrayList3.add(bb7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = xf4.C(((bb7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        bb7 bb7Var2 = new bb7(i, ((bb7) arrayList.get(i3)).k, false, false);
                        bb7Var2.z0 = ((bb7) arrayList.get(i3)).z0;
                        bb7Var2.O5(y4aVar.L, true);
                        arrayList4.add(bb7Var2);
                    }
                }
                bm.f3(new s4a(y4aVar, str, arrayList3, arrayList4));
                return;
            default:
                xcb xcbVar = y4aVar.a;
                if (str.equals(y4aVar.M)) {
                    if (y4aVar.r == 0) {
                        y4aVar.O.b(0);
                    }
                    y4aVar.e(arrayList2, arrayList, true);
                    if (y4aVar.r == 0) {
                        xcbVar.e(false, true);
                        gd6 gd6Var = xcbVar.e;
                        xcbVar.d.setText(ii6.M0(2131745440, null));
                        gd6Var.setVisibility(0);
                        gd6Var.setText(ii6.M0(2131745447, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public s4a(y4a y4aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = y4aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
