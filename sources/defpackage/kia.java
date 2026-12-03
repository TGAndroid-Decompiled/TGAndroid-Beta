package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kia {
    public static final vq3 m = new vq3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public wl3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public hia l;

    public static l36 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((iia) arrayList.get(0)).a;
        double d2 = ((iia) arrayList.get(0)).b;
        l36 l36Var = new l36((byte) 1);
        l36Var.b = d;
        l36Var.c = d2;
        l36Var.d = d;
        l36Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            iia iiaVar = (iia) arrayList.get(i);
            double d3 = iiaVar.a;
            double d4 = iiaVar.b;
            if (l36Var.b >= d3) {
                l36Var.b = d3;
            }
            if (l36Var.c >= d4) {
                l36Var.c = d4;
            }
            if (l36Var.d <= d3) {
                l36Var.d = d3;
            }
            if (l36Var.e <= d4) {
                l36Var.e = d4;
            }
        }
        return l36Var;
    }

    public static iia b(ArrayList arrayList) {
        iia iiaVar = new iia(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            iia iiaVar2 = (iia) arrayList.get(i);
            iiaVar.a += iiaVar2.a;
            iiaVar.b += iiaVar2.b;
        }
        iiaVar.a /= arrayList.size();
        iiaVar.b /= arrayList.size();
        return iiaVar;
    }

    public static double d(ArrayList arrayList, iia iiaVar, ArrayList arrayList2, double d) {
        iia iiaVar2 = iiaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            iia iiaVar3 = (iia) arrayList.get(i);
            double d3 = iiaVar3.a;
            double d4 = cos;
            double d5 = iiaVar2.a;
            double d6 = d3 - d5;
            double d7 = iiaVar3.b;
            double d8 = iiaVar2.b;
            double d9 = d7 - d8;
            d2 += ((iia) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            iiaVar2 = iiaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            iia iiaVar = (iia) arrayList.get(max - 1);
            iia iiaVar2 = (iia) arrayList.get(max);
            int i2 = max + 1;
            iia iiaVar3 = (iia) arrayList.get(i2);
            iiaVar.getClass();
            double a = iiaVar.a(iiaVar2.a, iiaVar2.b);
            double a2 = iiaVar.a(iiaVar3.a, iiaVar3.b);
            double a3 = iiaVar2.a(iiaVar3.a, iiaVar3.b);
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
            iia iiaVar = (iia) arrayList.get(i);
            arrayList2.add(new iia(iiaVar.a, iiaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new vh((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
