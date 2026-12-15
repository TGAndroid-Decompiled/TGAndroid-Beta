package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cma {
    public static final rr3 m = new rr3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public sm3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public zla l;

    public static a66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((ama) arrayList.get(0)).a;
        double d2 = ((ama) arrayList.get(0)).b;
        a66 a66Var = new a66((byte) 1);
        a66Var.b = d;
        a66Var.c = d2;
        a66Var.d = d;
        a66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            ama amaVar = (ama) arrayList.get(i);
            double d3 = amaVar.a;
            double d4 = amaVar.b;
            if (a66Var.b >= d3) {
                a66Var.b = d3;
            }
            if (a66Var.c >= d4) {
                a66Var.c = d4;
            }
            if (a66Var.d <= d3) {
                a66Var.d = d3;
            }
            if (a66Var.e <= d4) {
                a66Var.e = d4;
            }
        }
        return a66Var;
    }

    public static ama b(ArrayList arrayList) {
        ama amaVar = new ama(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            ama amaVar2 = (ama) arrayList.get(i);
            amaVar.a += amaVar2.a;
            amaVar.b += amaVar2.b;
        }
        amaVar.a /= arrayList.size();
        amaVar.b /= arrayList.size();
        return amaVar;
    }

    public static double d(ArrayList arrayList, ama amaVar, ArrayList arrayList2, double d) {
        ama amaVar2 = amaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            ama amaVar3 = (ama) arrayList.get(i);
            double d3 = amaVar3.a;
            double d4 = cos;
            double d5 = amaVar2.a;
            double d6 = d3 - d5;
            double d7 = amaVar3.b;
            double d8 = amaVar2.b;
            double d9 = d7 - d8;
            d2 += ((ama) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            amaVar2 = amaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            ama amaVar = (ama) arrayList.get(max - 1);
            ama amaVar2 = (ama) arrayList.get(max);
            int i2 = max + 1;
            ama amaVar3 = (ama) arrayList.get(i2);
            amaVar.getClass();
            double a = amaVar.a(amaVar2.a, amaVar2.b);
            double a2 = amaVar.a(amaVar3.a, amaVar3.b);
            double a3 = amaVar2.a(amaVar3.a, amaVar3.b);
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
            ama amaVar = (ama) arrayList.get(i);
            arrayList2.add(new ama(amaVar.a, amaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ii((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
