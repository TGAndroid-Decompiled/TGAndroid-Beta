package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ima {
    public static final ur3 m = new ur3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public bi3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public fma l;

    public static f66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((gma) arrayList.get(0)).a;
        double d2 = ((gma) arrayList.get(0)).b;
        f66 f66Var = new f66((byte) 1);
        f66Var.b = d;
        f66Var.c = d2;
        f66Var.d = d;
        f66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            gma gmaVar = (gma) arrayList.get(i);
            double d3 = gmaVar.a;
            double d4 = gmaVar.b;
            if (f66Var.b >= d3) {
                f66Var.b = d3;
            }
            if (f66Var.c >= d4) {
                f66Var.c = d4;
            }
            if (f66Var.d <= d3) {
                f66Var.d = d3;
            }
            if (f66Var.e <= d4) {
                f66Var.e = d4;
            }
        }
        return f66Var;
    }

    public static gma b(ArrayList arrayList) {
        gma gmaVar = new gma(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            gma gmaVar2 = (gma) arrayList.get(i);
            gmaVar.a += gmaVar2.a;
            gmaVar.b += gmaVar2.b;
        }
        gmaVar.a /= arrayList.size();
        gmaVar.b /= arrayList.size();
        return gmaVar;
    }

    public static double d(ArrayList arrayList, gma gmaVar, ArrayList arrayList2, double d) {
        gma gmaVar2 = gmaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            gma gmaVar3 = (gma) arrayList.get(i);
            double d3 = gmaVar3.a;
            double d4 = cos;
            double d5 = gmaVar2.a;
            double d6 = d3 - d5;
            double d7 = gmaVar3.b;
            double d8 = gmaVar2.b;
            double d9 = d7 - d8;
            d2 += ((gma) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            gmaVar2 = gmaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            gma gmaVar = (gma) arrayList.get(max - 1);
            gma gmaVar2 = (gma) arrayList.get(max);
            int i2 = max + 1;
            gma gmaVar3 = (gma) arrayList.get(i2);
            gmaVar.getClass();
            double a = gmaVar.a(gmaVar2.a, gmaVar2.b);
            double a2 = gmaVar.a(gmaVar3.a, gmaVar3.b);
            double a3 = gmaVar2.a(gmaVar3.a, gmaVar3.b);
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
            gma gmaVar = (gma) arrayList.get(i);
            arrayList2.add(new gma(gmaVar.a, gmaVar.b));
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
