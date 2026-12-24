package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class goa {
    public static final xr3 m = new xr3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public zh3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public doa l;

    public static r66 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((eoa) arrayList.get(0)).a;
        double d2 = ((eoa) arrayList.get(0)).b;
        r66 r66Var = new r66((byte) 2);
        r66Var.b = d;
        r66Var.c = d2;
        r66Var.d = d;
        r66Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            eoa eoaVar = (eoa) arrayList.get(i);
            double d3 = eoaVar.a;
            double d4 = eoaVar.b;
            if (r66Var.b >= d3) {
                r66Var.b = d3;
            }
            if (r66Var.c >= d4) {
                r66Var.c = d4;
            }
            if (r66Var.d <= d3) {
                r66Var.d = d3;
            }
            if (r66Var.e <= d4) {
                r66Var.e = d4;
            }
        }
        return r66Var;
    }

    public static eoa b(ArrayList arrayList) {
        eoa eoaVar = new eoa(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            eoa eoaVar2 = (eoa) arrayList.get(i);
            eoaVar.a += eoaVar2.a;
            eoaVar.b += eoaVar2.b;
        }
        eoaVar.a /= arrayList.size();
        eoaVar.b /= arrayList.size();
        return eoaVar;
    }

    public static double d(ArrayList arrayList, eoa eoaVar, ArrayList arrayList2, double d) {
        eoa eoaVar2 = eoaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            eoa eoaVar3 = (eoa) arrayList.get(i);
            double d3 = eoaVar3.a;
            double d4 = cos;
            double d5 = eoaVar2.a;
            double d6 = d3 - d5;
            double d7 = eoaVar3.b;
            double d8 = eoaVar2.b;
            double d9 = d7 - d8;
            d2 += ((eoa) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            eoaVar2 = eoaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            eoa eoaVar = (eoa) arrayList.get(max - 1);
            eoa eoaVar2 = (eoa) arrayList.get(max);
            int i2 = max + 1;
            eoa eoaVar3 = (eoa) arrayList.get(i2);
            eoaVar.getClass();
            double a = eoaVar.a(eoaVar2.a, eoaVar2.b);
            double a2 = eoaVar.a(eoaVar3.a, eoaVar3.b);
            double a3 = eoaVar2.a(eoaVar3.a, eoaVar3.b);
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
            eoa eoaVar = (eoa) arrayList.get(i);
            arrayList2.add(new eoa(eoaVar.a, eoaVar.b));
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
