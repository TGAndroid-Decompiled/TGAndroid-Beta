package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uha {
    public static final bq3 m = new bq3("ShapeDetector", true);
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
    public rha l;

    public static s26 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((sha) arrayList.get(0)).a;
        double d2 = ((sha) arrayList.get(0)).b;
        s26 s26Var = new s26((byte) 1);
        s26Var.b = d;
        s26Var.c = d2;
        s26Var.d = d;
        s26Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            sha shaVar = (sha) arrayList.get(i);
            double d3 = shaVar.a;
            double d4 = shaVar.b;
            if (s26Var.b >= d3) {
                s26Var.b = d3;
            }
            if (s26Var.c >= d4) {
                s26Var.c = d4;
            }
            if (s26Var.d <= d3) {
                s26Var.d = d3;
            }
            if (s26Var.e <= d4) {
                s26Var.e = d4;
            }
        }
        return s26Var;
    }

    public static sha b(ArrayList arrayList) {
        sha shaVar = new sha(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            sha shaVar2 = (sha) arrayList.get(i);
            shaVar.a += shaVar2.a;
            shaVar.b += shaVar2.b;
        }
        shaVar.a /= arrayList.size();
        shaVar.b /= arrayList.size();
        return shaVar;
    }

    public static double d(ArrayList arrayList, sha shaVar, ArrayList arrayList2, double d) {
        sha shaVar2 = shaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            sha shaVar3 = (sha) arrayList.get(i);
            double d3 = shaVar3.a;
            double d4 = cos;
            double d5 = shaVar2.a;
            double d6 = d3 - d5;
            double d7 = shaVar3.b;
            double d8 = shaVar2.b;
            double d9 = d7 - d8;
            d2 += ((sha) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            shaVar2 = shaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            sha shaVar = (sha) arrayList.get(max - 1);
            sha shaVar2 = (sha) arrayList.get(max);
            int i2 = max + 1;
            sha shaVar3 = (sha) arrayList.get(i2);
            shaVar.getClass();
            double a = shaVar.a(shaVar2.a, shaVar2.b);
            double a2 = shaVar.a(shaVar3.a, shaVar3.b);
            double a3 = shaVar2.a(shaVar3.a, shaVar3.b);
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
            sha shaVar = (sha) arrayList.get(i);
            arrayList2.add(new sha(shaVar.a, shaVar.b));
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
