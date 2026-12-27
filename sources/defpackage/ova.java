package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ova {
    public static final kv3 m = new kv3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public eq3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public lva l;

    public static lc6 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((mva) arrayList.get(0)).a;
        double d2 = ((mva) arrayList.get(0)).b;
        lc6 lc6Var = new lc6((byte) 2);
        lc6Var.b = d;
        lc6Var.c = d2;
        lc6Var.d = d;
        lc6Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            mva mvaVar = (mva) arrayList.get(i);
            double d3 = mvaVar.a;
            double d4 = mvaVar.b;
            if (lc6Var.b >= d3) {
                lc6Var.b = d3;
            }
            if (lc6Var.c >= d4) {
                lc6Var.c = d4;
            }
            if (lc6Var.d <= d3) {
                lc6Var.d = d3;
            }
            if (lc6Var.e <= d4) {
                lc6Var.e = d4;
            }
        }
        return lc6Var;
    }

    public static mva b(ArrayList arrayList) {
        mva mvaVar = new mva(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            mva mvaVar2 = (mva) arrayList.get(i);
            mvaVar.a += mvaVar2.a;
            mvaVar.b += mvaVar2.b;
        }
        mvaVar.a /= arrayList.size();
        mvaVar.b /= arrayList.size();
        return mvaVar;
    }

    public static double d(ArrayList arrayList, mva mvaVar, ArrayList arrayList2, double d) {
        mva mvaVar2 = mvaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            mva mvaVar3 = (mva) arrayList.get(i);
            double d3 = mvaVar3.a;
            double d4 = cos;
            double d5 = mvaVar2.a;
            double d6 = d3 - d5;
            double d7 = mvaVar3.b;
            double d8 = mvaVar2.b;
            double d9 = d7 - d8;
            d2 += ((mva) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            mvaVar2 = mvaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            mva mvaVar = (mva) arrayList.get(max - 1);
            mva mvaVar2 = (mva) arrayList.get(max);
            int i2 = max + 1;
            mva mvaVar3 = (mva) arrayList.get(i2);
            mvaVar.getClass();
            double a = mvaVar.a(mvaVar2.a, mvaVar2.b);
            double a2 = mvaVar.a(mvaVar3.a, mvaVar3.b);
            double a3 = mvaVar2.a(mvaVar3.a, mvaVar3.b);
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
            mva mvaVar = (mva) arrayList.get(i);
            arrayList2.add(new mva(mvaVar.a, mvaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ij((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
