package defpackage;

import java.util.ArrayList;
public final class uz9 implements Runnable {
    public final byte a = 1;
    public final b0a b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public uz9(b0a b0aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = b0aVar;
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
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                int i = b0aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = le4.D(((z77) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        z77 z77Var = new z77(i, ((z77) arrayList2.get(i2)).k, false, false);
                        z77Var.z0 = ((z77) arrayList2.get(i2)).z0;
                        z77Var.a6(b0aVar.O, true);
                        arrayList3.add(z77Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = le4.D(((z77) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        z77 z77Var2 = new z77(i, ((z77) arrayList.get(i3)).k, false, false);
                        z77Var2.z0 = ((z77) arrayList.get(i3)).z0;
                        z77Var2.a6(b0aVar.O, true);
                        arrayList4.add(z77Var2);
                    }
                }
                pm.h3(new uz9(b0aVar, str, arrayList3, arrayList4));
                return;
            default:
                r5b r5bVar = b0aVar.a;
                if (str.equals(b0aVar.P)) {
                    if (b0aVar.r == 0) {
                        b0aVar.R.b(0);
                    }
                    b0aVar.e(arrayList2, arrayList, true);
                    if (b0aVar.r == 0) {
                        r5bVar.e(false, true);
                        aa6 aa6Var = r5bVar.e;
                        r5bVar.d.setText(rf6.M0(2131745329, null));
                        aa6Var.setVisibility(0);
                        aa6Var.setText(rf6.M0(2131745336, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public uz9(b0a b0aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = b0aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
