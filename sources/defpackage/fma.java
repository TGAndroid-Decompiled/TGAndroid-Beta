package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fma {
    public static final tr3 m = new tr3("ShapeDetector", true);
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
    public cma l;

    public static c66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((dma) arrayList.get(0)).a;
        double d2 = ((dma) arrayList.get(0)).b;
        c66 c66Var = new c66((byte) 1);
        c66Var.b = d;
        c66Var.c = d2;
        c66Var.d = d;
        c66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            dma dmaVar = (dma) arrayList.get(i);
            double d3 = dmaVar.a;
            double d4 = dmaVar.b;
            if (c66Var.b >= d3) {
                c66Var.b = d3;
            }
            if (c66Var.c >= d4) {
                c66Var.c = d4;
            }
            if (c66Var.d <= d3) {
                c66Var.d = d3;
            }
            if (c66Var.e <= d4) {
                c66Var.e = d4;
            }
        }
        return c66Var;
    }

    public static dma b(ArrayList arrayList) {
        dma dmaVar = new dma(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            dma dmaVar2 = (dma) arrayList.get(i);
            dmaVar.a += dmaVar2.a;
            dmaVar.b += dmaVar2.b;
        }
        dmaVar.a /= arrayList.size();
        dmaVar.b /= arrayList.size();
        return dmaVar;
    }

    public static double d(ArrayList arrayList, dma dmaVar, ArrayList arrayList2, double d) {
        dma dmaVar2 = dmaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            dma dmaVar3 = (dma) arrayList.get(i);
            double d3 = dmaVar3.a;
            double d4 = cos;
            double d5 = dmaVar2.a;
            double d6 = d3 - d5;
            double d7 = dmaVar3.b;
            double d8 = dmaVar2.b;
            double d9 = d7 - d8;
            d2 += ((dma) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            dmaVar2 = dmaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            dma dmaVar = (dma) arrayList.get(max - 1);
            dma dmaVar2 = (dma) arrayList.get(max);
            int i2 = max + 1;
            dma dmaVar3 = (dma) arrayList.get(i2);
            dmaVar.getClass();
            double a = dmaVar.a(dmaVar2.a, dmaVar2.b);
            double a2 = dmaVar.a(dmaVar3.a, dmaVar3.b);
            double a3 = dmaVar2.a(dmaVar3.a, dmaVar3.b);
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
            dma dmaVar = (dma) arrayList.get(i);
            arrayList2.add(new dma(dmaVar.a, dmaVar.b));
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
