package defpackage;

import java.util.ArrayList;
public final class o6a implements Runnable {
    public final byte a = 1;
    public final w6a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public o6a(w6a w6aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = w6aVar;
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
        w6a w6aVar = this.b;
        switch (b) {
            case 0:
                int i = w6aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = uf4.D(((fc7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        fc7 fc7Var = new fc7(i, ((fc7) arrayList2.get(i2)).k, false, false);
                        fc7Var.z0 = ((fc7) arrayList2.get(i2)).z0;
                        fc7Var.W5(w6aVar.L, true);
                        arrayList3.add(fc7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = uf4.D(((fc7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        fc7 fc7Var2 = new fc7(i, ((fc7) arrayList.get(i3)).k, false, false);
                        fc7Var2.z0 = ((fc7) arrayList.get(i3)).z0;
                        fc7Var2.W5(w6aVar.L, true);
                        arrayList4.add(fc7Var2);
                    }
                }
                bm.g3(new o6a(w6aVar, str, arrayList3, arrayList4));
                return;
            default:
                teb tebVar = w6aVar.a;
                if (str.equals(w6aVar.M)) {
                    if (w6aVar.r == 0) {
                        w6aVar.O.b(0);
                    }
                    w6aVar.e(arrayList2, arrayList, true);
                    if (w6aVar.r == 0) {
                        tebVar.e(false, true);
                        ud6 ud6Var = tebVar.e;
                        tebVar.d.setText(wi6.M0(2131745390, null));
                        ud6Var.setVisibility(0);
                        ud6Var.setText(wi6.M0(2131745397, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public o6a(w6a w6aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = w6aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
