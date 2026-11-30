package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kfa {
    public static final ep3 m = new ep3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public ik3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public hfa l;

    public static r06 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((ifa) arrayList.get(0)).a;
        double d2 = ((ifa) arrayList.get(0)).b;
        r06 r06Var = new r06((byte) 1);
        r06Var.b = d;
        r06Var.c = d2;
        r06Var.d = d;
        r06Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            ifa ifaVar = (ifa) arrayList.get(i);
            double d3 = ifaVar.a;
            double d4 = ifaVar.b;
            if (r06Var.b >= d3) {
                r06Var.b = d3;
            }
            if (r06Var.c >= d4) {
                r06Var.c = d4;
            }
            if (r06Var.d <= d3) {
                r06Var.d = d3;
            }
            if (r06Var.e <= d4) {
                r06Var.e = d4;
            }
        }
        return r06Var;
    }

    public static ifa b(ArrayList arrayList) {
        ifa ifaVar = new ifa(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            ifa ifaVar2 = (ifa) arrayList.get(i);
            ifaVar.a += ifaVar2.a;
            ifaVar.b += ifaVar2.b;
        }
        ifaVar.a /= arrayList.size();
        ifaVar.b /= arrayList.size();
        return ifaVar;
    }

    public static double d(ArrayList arrayList, ifa ifaVar, ArrayList arrayList2, double d) {
        ifa ifaVar2 = ifaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            ifa ifaVar3 = (ifa) arrayList.get(i);
            double d3 = ifaVar3.a;
            double d4 = cos;
            double d5 = ifaVar2.a;
            double d6 = d3 - d5;
            double d7 = ifaVar3.b;
            double d8 = ifaVar2.b;
            double d9 = d7 - d8;
            d2 += ((ifa) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            ifaVar2 = ifaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            ifa ifaVar = (ifa) arrayList.get(max - 1);
            ifa ifaVar2 = (ifa) arrayList.get(max);
            int i2 = max + 1;
            ifa ifaVar3 = (ifa) arrayList.get(i2);
            ifaVar.getClass();
            double a = ifaVar.a(ifaVar2.a, ifaVar2.b);
            double a2 = ifaVar.a(ifaVar3.a, ifaVar3.b);
            double a3 = ifaVar2.a(ifaVar3.a, ifaVar3.b);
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
            ifa ifaVar = (ifa) arrayList.get(i);
            arrayList2.add(new ifa(ifaVar.a, ifaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new nh((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
