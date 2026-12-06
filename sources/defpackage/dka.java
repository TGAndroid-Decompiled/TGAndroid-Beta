package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dka {
    public static final br3 m = new br3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public cm3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public aka l;

    public static b46 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((bka) arrayList.get(0)).a;
        double d2 = ((bka) arrayList.get(0)).b;
        b46 b46Var = new b46((byte) 1);
        b46Var.b = d;
        b46Var.c = d2;
        b46Var.d = d;
        b46Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            bka bkaVar = (bka) arrayList.get(i);
            double d3 = bkaVar.a;
            double d4 = bkaVar.b;
            if (b46Var.b >= d3) {
                b46Var.b = d3;
            }
            if (b46Var.c >= d4) {
                b46Var.c = d4;
            }
            if (b46Var.d <= d3) {
                b46Var.d = d3;
            }
            if (b46Var.e <= d4) {
                b46Var.e = d4;
            }
        }
        return b46Var;
    }

    public static bka b(ArrayList arrayList) {
        bka bkaVar = new bka(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            bka bkaVar2 = (bka) arrayList.get(i);
            bkaVar.a += bkaVar2.a;
            bkaVar.b += bkaVar2.b;
        }
        bkaVar.a /= arrayList.size();
        bkaVar.b /= arrayList.size();
        return bkaVar;
    }

    public static double d(ArrayList arrayList, bka bkaVar, ArrayList arrayList2, double d) {
        bka bkaVar2 = bkaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            bka bkaVar3 = (bka) arrayList.get(i);
            double d3 = bkaVar3.a;
            double d4 = cos;
            double d5 = bkaVar2.a;
            double d6 = d3 - d5;
            double d7 = bkaVar3.b;
            double d8 = bkaVar2.b;
            double d9 = d7 - d8;
            d2 += ((bka) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            bkaVar2 = bkaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            bka bkaVar = (bka) arrayList.get(max - 1);
            bka bkaVar2 = (bka) arrayList.get(max);
            int i2 = max + 1;
            bka bkaVar3 = (bka) arrayList.get(i2);
            bkaVar.getClass();
            double a = bkaVar.a(bkaVar2.a, bkaVar2.b);
            double a2 = bkaVar.a(bkaVar3.a, bkaVar3.b);
            double a3 = bkaVar2.a(bkaVar3.a, bkaVar3.b);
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
            bka bkaVar = (bka) arrayList.get(i);
            arrayList2.add(new bka(bkaVar.a, bkaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ci((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
