package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rha {
    public static final aq3 m = new aq3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public dl3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public oha l;

    public static r26 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((pha) arrayList.get(0)).a;
        double d2 = ((pha) arrayList.get(0)).b;
        r26 r26Var = new r26((byte) 1);
        r26Var.b = d;
        r26Var.c = d2;
        r26Var.d = d;
        r26Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            pha phaVar = (pha) arrayList.get(i);
            double d3 = phaVar.a;
            double d4 = phaVar.b;
            if (r26Var.b >= d3) {
                r26Var.b = d3;
            }
            if (r26Var.c >= d4) {
                r26Var.c = d4;
            }
            if (r26Var.d <= d3) {
                r26Var.d = d3;
            }
            if (r26Var.e <= d4) {
                r26Var.e = d4;
            }
        }
        return r26Var;
    }

    public static pha b(ArrayList arrayList) {
        pha phaVar = new pha(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            pha phaVar2 = (pha) arrayList.get(i);
            phaVar.a += phaVar2.a;
            phaVar.b += phaVar2.b;
        }
        phaVar.a /= arrayList.size();
        phaVar.b /= arrayList.size();
        return phaVar;
    }

    public static double d(ArrayList arrayList, pha phaVar, ArrayList arrayList2, double d) {
        pha phaVar2 = phaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            pha phaVar3 = (pha) arrayList.get(i);
            double d3 = phaVar3.a;
            double d4 = cos;
            double d5 = phaVar2.a;
            double d6 = d3 - d5;
            double d7 = phaVar3.b;
            double d8 = phaVar2.b;
            double d9 = d7 - d8;
            d2 += ((pha) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            phaVar2 = phaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            pha phaVar = (pha) arrayList.get(max - 1);
            pha phaVar2 = (pha) arrayList.get(max);
            int i2 = max + 1;
            pha phaVar3 = (pha) arrayList.get(i2);
            phaVar.getClass();
            double a = phaVar.a(phaVar2.a, phaVar2.b);
            double a2 = phaVar.a(phaVar3.a, phaVar3.b);
            double a3 = phaVar2.a(phaVar3.a, phaVar3.b);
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
            pha phaVar = (pha) arrayList.get(i);
            arrayList2.add(new pha(phaVar.a, phaVar.b));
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
