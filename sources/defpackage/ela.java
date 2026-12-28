package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ela {
    public static final js3 m = new js3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public en3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public bla l;

    public static n66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((cla) arrayList.get(0)).a;
        double d2 = ((cla) arrayList.get(0)).b;
        n66 n66Var = new n66((byte) 2);
        n66Var.b = d;
        n66Var.c = d2;
        n66Var.d = d;
        n66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            cla claVar = (cla) arrayList.get(i);
            double d3 = claVar.a;
            double d4 = claVar.b;
            if (n66Var.b >= d3) {
                n66Var.b = d3;
            }
            if (n66Var.c >= d4) {
                n66Var.c = d4;
            }
            if (n66Var.d <= d3) {
                n66Var.d = d3;
            }
            if (n66Var.e <= d4) {
                n66Var.e = d4;
            }
        }
        return n66Var;
    }

    public static cla b(ArrayList arrayList) {
        cla claVar = new cla(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            cla claVar2 = (cla) arrayList.get(i);
            claVar.a += claVar2.a;
            claVar.b += claVar2.b;
        }
        claVar.a /= arrayList.size();
        claVar.b /= arrayList.size();
        return claVar;
    }

    public static double d(ArrayList arrayList, cla claVar, ArrayList arrayList2, double d) {
        cla claVar2 = claVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            cla claVar3 = (cla) arrayList.get(i);
            double d3 = claVar3.a;
            double d4 = cos;
            double d5 = claVar2.a;
            double d6 = d3 - d5;
            double d7 = claVar3.b;
            double d8 = claVar2.b;
            double d9 = d7 - d8;
            d2 += ((cla) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            claVar2 = claVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            cla claVar = (cla) arrayList.get(max - 1);
            cla claVar2 = (cla) arrayList.get(max);
            int i2 = max + 1;
            cla claVar3 = (cla) arrayList.get(i2);
            claVar.getClass();
            double a = claVar.a(claVar2.a, claVar2.b);
            double a2 = claVar.a(claVar3.a, claVar3.b);
            double a3 = claVar2.a(claVar3.a, claVar3.b);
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
            cla claVar = (cla) arrayList.get(i);
            arrayList2.add(new cla(claVar.a, claVar.b));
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
            alertDialog$Builder.a.V = "Shape?";
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new zi((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
