package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vha {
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
    public sha l;

    public static r26 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((tha) arrayList.get(0)).a;
        double d2 = ((tha) arrayList.get(0)).b;
        r26 r26Var = new r26((byte) 1);
        r26Var.b = d;
        r26Var.c = d2;
        r26Var.d = d;
        r26Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            tha thaVar = (tha) arrayList.get(i);
            double d3 = thaVar.a;
            double d4 = thaVar.b;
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

    public static tha b(ArrayList arrayList) {
        tha thaVar = new tha(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            tha thaVar2 = (tha) arrayList.get(i);
            thaVar.a += thaVar2.a;
            thaVar.b += thaVar2.b;
        }
        thaVar.a /= arrayList.size();
        thaVar.b /= arrayList.size();
        return thaVar;
    }

    public static double d(ArrayList arrayList, tha thaVar, ArrayList arrayList2, double d) {
        tha thaVar2 = thaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            tha thaVar3 = (tha) arrayList.get(i);
            double d3 = thaVar3.a;
            double d4 = cos;
            double d5 = thaVar2.a;
            double d6 = d3 - d5;
            double d7 = thaVar3.b;
            double d8 = thaVar2.b;
            double d9 = d7 - d8;
            d2 += ((tha) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            thaVar2 = thaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            tha thaVar = (tha) arrayList.get(max - 1);
            tha thaVar2 = (tha) arrayList.get(max);
            int i2 = max + 1;
            tha thaVar3 = (tha) arrayList.get(i2);
            thaVar.getClass();
            double a = thaVar.a(thaVar2.a, thaVar2.b);
            double a2 = thaVar.a(thaVar3.a, thaVar3.b);
            double a3 = thaVar2.a(thaVar3.a, thaVar3.b);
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
            tha thaVar = (tha) arrayList.get(i);
            arrayList2.add(new tha(thaVar.a, thaVar.b));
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
