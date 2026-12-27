package defpackage;

import java.util.ArrayList;
public final class qda implements Runnable {
    public final byte a = 1;
    public final yda b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public qda(yda ydaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = ydaVar;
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
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                int i = ydaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = hk4.D(((vh7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        vh7 vh7Var = new vh7(i, ((vh7) arrayList2.get(i2)).k, false, false);
                        vh7Var.z0 = ((vh7) arrayList2.get(i2)).z0;
                        vh7Var.Y5(ydaVar.O, true);
                        arrayList3.add(vh7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = hk4.D(((vh7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        vh7 vh7Var2 = new vh7(i, ((vh7) arrayList.get(i3)).k, false, false);
                        vh7Var2.z0 = ((vh7) arrayList.get(i3)).z0;
                        vh7Var2.Y5(ydaVar.O, true);
                        arrayList4.add(vh7Var2);
                    }
                }
                an.h3(new qda(ydaVar, str, arrayList3, arrayList4));
                return;
            default:
                hmb hmbVar = ydaVar.a;
                if (str.equals(ydaVar.P)) {
                    if (ydaVar.r == 0) {
                        ydaVar.R.b(0);
                    }
                    ydaVar.e(arrayList2, arrayList, true);
                    if (ydaVar.r == 0) {
                        hmbVar.e(false, true);
                        pj6 pj6Var = hmbVar.e;
                        hmbVar.d.setText(qo6.M0(2131745362, null));
                        pj6Var.setVisibility(0);
                        pj6Var.setText(qo6.M0(2131745369, null));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qda(yda ydaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = ydaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
