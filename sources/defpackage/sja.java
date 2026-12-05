package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sja {
    public static final wq3 m = new wq3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public wl3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public pja l;

    public static w36 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((qja) arrayList.get(0)).a;
        double d2 = ((qja) arrayList.get(0)).b;
        w36 w36Var = new w36((byte) 1);
        w36Var.b = d;
        w36Var.c = d2;
        w36Var.d = d;
        w36Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            qja qjaVar = (qja) arrayList.get(i);
            double d3 = qjaVar.a;
            double d4 = qjaVar.b;
            if (w36Var.b >= d3) {
                w36Var.b = d3;
            }
            if (w36Var.c >= d4) {
                w36Var.c = d4;
            }
            if (w36Var.d <= d3) {
                w36Var.d = d3;
            }
            if (w36Var.e <= d4) {
                w36Var.e = d4;
            }
        }
        return w36Var;
    }

    public static qja b(ArrayList arrayList) {
        qja qjaVar = new qja(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            qja qjaVar2 = (qja) arrayList.get(i);
            qjaVar.a += qjaVar2.a;
            qjaVar.b += qjaVar2.b;
        }
        qjaVar.a /= arrayList.size();
        qjaVar.b /= arrayList.size();
        return qjaVar;
    }

    public static double d(ArrayList arrayList, qja qjaVar, ArrayList arrayList2, double d) {
        qja qjaVar2 = qjaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            qja qjaVar3 = (qja) arrayList.get(i);
            double d3 = qjaVar3.a;
            double d4 = cos;
            double d5 = qjaVar2.a;
            double d6 = d3 - d5;
            double d7 = qjaVar3.b;
            double d8 = qjaVar2.b;
            double d9 = d7 - d8;
            d2 += ((qja) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            qjaVar2 = qjaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            qja qjaVar = (qja) arrayList.get(max - 1);
            qja qjaVar2 = (qja) arrayList.get(max);
            int i2 = max + 1;
            qja qjaVar3 = (qja) arrayList.get(i2);
            qjaVar.getClass();
            double a = qjaVar.a(qjaVar2.a, qjaVar2.b);
            double a2 = qjaVar.a(qjaVar3.a, qjaVar3.b);
            double a3 = qjaVar2.a(qjaVar3.a, qjaVar3.b);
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
            qja qjaVar = (qja) arrayList.get(i);
            arrayList2.add(new qja(qjaVar.a, qjaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new wh((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
