package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ska {
    public static final dr3 m = new dr3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public fm3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public pka l;

    public static e56 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((qka) arrayList.get(0)).a;
        double d2 = ((qka) arrayList.get(0)).b;
        e56 e56Var = new e56((byte) 1);
        e56Var.b = d;
        e56Var.c = d2;
        e56Var.d = d;
        e56Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            qka qkaVar = (qka) arrayList.get(i);
            double d3 = qkaVar.a;
            double d4 = qkaVar.b;
            if (e56Var.b >= d3) {
                e56Var.b = d3;
            }
            if (e56Var.c >= d4) {
                e56Var.c = d4;
            }
            if (e56Var.d <= d3) {
                e56Var.d = d3;
            }
            if (e56Var.e <= d4) {
                e56Var.e = d4;
            }
        }
        return e56Var;
    }

    public static qka b(ArrayList arrayList) {
        qka qkaVar = new qka(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            qka qkaVar2 = (qka) arrayList.get(i);
            qkaVar.a += qkaVar2.a;
            qkaVar.b += qkaVar2.b;
        }
        qkaVar.a /= arrayList.size();
        qkaVar.b /= arrayList.size();
        return qkaVar;
    }

    public static double d(ArrayList arrayList, qka qkaVar, ArrayList arrayList2, double d) {
        qka qkaVar2 = qkaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            qka qkaVar3 = (qka) arrayList.get(i);
            double d3 = qkaVar3.a;
            double d4 = cos;
            double d5 = qkaVar2.a;
            double d6 = d3 - d5;
            double d7 = qkaVar3.b;
            double d8 = qkaVar2.b;
            double d9 = d7 - d8;
            d2 += ((qka) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            qkaVar2 = qkaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            qka qkaVar = (qka) arrayList.get(max - 1);
            qka qkaVar2 = (qka) arrayList.get(max);
            int i2 = max + 1;
            qka qkaVar3 = (qka) arrayList.get(i2);
            qkaVar.getClass();
            double a = qkaVar.a(qkaVar2.a, qkaVar2.b);
            double a2 = qkaVar.a(qkaVar3.a, qkaVar3.b);
            double a3 = qkaVar2.a(qkaVar3.a, qkaVar3.b);
            if ((Math.acos((((a2 * a2) + (a * a)) - (a3 * a3)) / ((a * 2.0d) * a2)) / 3.141592653589793d) * 180.0d > 18.0d) {
                if (i > 0) {
                    i--;
                } else {
                    return max;
                }
            }
            max = i2;
        }
        return -1;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            qka qkaVar = (qka) arrayList.get(i);
            arrayList2.add(new qka(qkaVar.a, qkaVar.b));
        }
        return arrayList2;
    }

    public final void c() {
        ArrayList arrayList;
        synchronized (this) {
            this.b.clear();
        }
        m.cancelRunnable(this.l);
        this.k.set(false);
        this.d = false;
        if (this.h && (arrayList = this.i) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f);
            alertDialog$Builder.a.S = "Shape?";
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new hi((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
