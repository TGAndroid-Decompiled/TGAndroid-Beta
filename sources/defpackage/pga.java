package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pga {
    public static final uq3 m = new uq3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public ol3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public lga l;

    public static f36 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((nga) arrayList.get(0)).a;
        double d2 = ((nga) arrayList.get(0)).b;
        f36 f36Var = new f36((byte) 2);
        f36Var.b = d;
        f36Var.c = d2;
        f36Var.d = d;
        f36Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            nga ngaVar = (nga) arrayList.get(i);
            double d3 = ngaVar.a;
            double d4 = ngaVar.b;
            if (f36Var.b >= d3) {
                f36Var.b = d3;
            }
            if (f36Var.c >= d4) {
                f36Var.c = d4;
            }
            if (f36Var.d <= d3) {
                f36Var.d = d3;
            }
            if (f36Var.e <= d4) {
                f36Var.e = d4;
            }
        }
        return f36Var;
    }

    public static nga b(ArrayList arrayList) {
        nga ngaVar = new nga(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            nga ngaVar2 = (nga) arrayList.get(i);
            ngaVar.a += ngaVar2.a;
            ngaVar.b += ngaVar2.b;
        }
        ngaVar.a /= arrayList.size();
        ngaVar.b /= arrayList.size();
        return ngaVar;
    }

    public static double d(ArrayList arrayList, nga ngaVar, ArrayList arrayList2, double d) {
        nga ngaVar2 = ngaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            nga ngaVar3 = (nga) arrayList.get(i);
            double d3 = ngaVar3.a;
            double d4 = cos;
            double d5 = ngaVar2.a;
            double d6 = d3 - d5;
            double d7 = ngaVar3.b;
            double d8 = ngaVar2.b;
            double d9 = d7 - d8;
            d2 += ((nga) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            ngaVar2 = ngaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            nga ngaVar = (nga) arrayList.get(max - 1);
            nga ngaVar2 = (nga) arrayList.get(max);
            int i2 = max + 1;
            nga ngaVar3 = (nga) arrayList.get(i2);
            ngaVar.getClass();
            double a = ngaVar.a(ngaVar2.a, ngaVar2.b);
            double a2 = ngaVar.a(ngaVar3.a, ngaVar3.b);
            double a3 = ngaVar2.a(ngaVar3.a, ngaVar3.b);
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
            nga ngaVar = (nga) arrayList.get(i);
            arrayList2.add(new nga(ngaVar.a, ngaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new cj((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
