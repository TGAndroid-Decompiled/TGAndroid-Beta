package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gma {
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
    public dma l;

    public static d66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((ema) arrayList.get(0)).a;
        double d2 = ((ema) arrayList.get(0)).b;
        d66 d66Var = new d66((byte) 1);
        d66Var.b = d;
        d66Var.c = d2;
        d66Var.d = d;
        d66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            ema emaVar = (ema) arrayList.get(i);
            double d3 = emaVar.a;
            double d4 = emaVar.b;
            if (d66Var.b >= d3) {
                d66Var.b = d3;
            }
            if (d66Var.c >= d4) {
                d66Var.c = d4;
            }
            if (d66Var.d <= d3) {
                d66Var.d = d3;
            }
            if (d66Var.e <= d4) {
                d66Var.e = d4;
            }
        }
        return d66Var;
    }

    public static ema b(ArrayList arrayList) {
        ema emaVar = new ema(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            ema emaVar2 = (ema) arrayList.get(i);
            emaVar.a += emaVar2.a;
            emaVar.b += emaVar2.b;
        }
        emaVar.a /= arrayList.size();
        emaVar.b /= arrayList.size();
        return emaVar;
    }

    public static double d(ArrayList arrayList, ema emaVar, ArrayList arrayList2, double d) {
        ema emaVar2 = emaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            ema emaVar3 = (ema) arrayList.get(i);
            double d3 = emaVar3.a;
            double d4 = cos;
            double d5 = emaVar2.a;
            double d6 = d3 - d5;
            double d7 = emaVar3.b;
            double d8 = emaVar2.b;
            double d9 = d7 - d8;
            d2 += ((ema) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            emaVar2 = emaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            ema emaVar = (ema) arrayList.get(max - 1);
            ema emaVar2 = (ema) arrayList.get(max);
            int i2 = max + 1;
            ema emaVar3 = (ema) arrayList.get(i2);
            emaVar.getClass();
            double a = emaVar.a(emaVar2.a, emaVar2.b);
            double a2 = emaVar.a(emaVar3.a, emaVar3.b);
            double a3 = emaVar2.a(emaVar3.a, emaVar3.b);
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
            ema emaVar = (ema) arrayList.get(i);
            arrayList2.add(new ema(emaVar.a, emaVar.b));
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
