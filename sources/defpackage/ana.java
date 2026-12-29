package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ana {
    public static final ks3 m = new ks3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public fn3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public wma l;

    public static q66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((yma) arrayList.get(0)).a;
        double d2 = ((yma) arrayList.get(0)).b;
        q66 q66Var = new q66((byte) 2);
        q66Var.b = d;
        q66Var.c = d2;
        q66Var.d = d;
        q66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            yma ymaVar = (yma) arrayList.get(i);
            double d3 = ymaVar.a;
            double d4 = ymaVar.b;
            if (q66Var.b >= d3) {
                q66Var.b = d3;
            }
            if (q66Var.c >= d4) {
                q66Var.c = d4;
            }
            if (q66Var.d <= d3) {
                q66Var.d = d3;
            }
            if (q66Var.e <= d4) {
                q66Var.e = d4;
            }
        }
        return q66Var;
    }

    public static yma b(ArrayList arrayList) {
        yma ymaVar = new yma(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            yma ymaVar2 = (yma) arrayList.get(i);
            ymaVar.a += ymaVar2.a;
            ymaVar.b += ymaVar2.b;
        }
        ymaVar.a /= arrayList.size();
        ymaVar.b /= arrayList.size();
        return ymaVar;
    }

    public static double d(ArrayList arrayList, yma ymaVar, ArrayList arrayList2, double d) {
        yma ymaVar2 = ymaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            yma ymaVar3 = (yma) arrayList.get(i);
            double d3 = ymaVar3.a;
            double d4 = cos;
            double d5 = ymaVar2.a;
            double d6 = d3 - d5;
            double d7 = ymaVar3.b;
            double d8 = ymaVar2.b;
            double d9 = d7 - d8;
            d2 += ((yma) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            ymaVar2 = ymaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            yma ymaVar = (yma) arrayList.get(max - 1);
            yma ymaVar2 = (yma) arrayList.get(max);
            int i2 = max + 1;
            yma ymaVar3 = (yma) arrayList.get(i2);
            ymaVar.getClass();
            double a = ymaVar.a(ymaVar2.a, ymaVar2.b);
            double a2 = ymaVar.a(ymaVar3.a, ymaVar3.b);
            double a3 = ymaVar2.a(ymaVar3.a, ymaVar3.b);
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
            yma ymaVar = (yma) arrayList.get(i);
            arrayList2.add(new yma(ymaVar.a, ymaVar.b));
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
