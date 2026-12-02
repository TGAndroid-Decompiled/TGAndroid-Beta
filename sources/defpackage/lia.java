package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lia {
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
    public iia l;

    public static m36 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((jia) arrayList.get(0)).a;
        double d2 = ((jia) arrayList.get(0)).b;
        m36 m36Var = new m36((byte) 1);
        m36Var.b = d;
        m36Var.c = d2;
        m36Var.d = d;
        m36Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            jia jiaVar = (jia) arrayList.get(i);
            double d3 = jiaVar.a;
            double d4 = jiaVar.b;
            if (m36Var.b >= d3) {
                m36Var.b = d3;
            }
            if (m36Var.c >= d4) {
                m36Var.c = d4;
            }
            if (m36Var.d <= d3) {
                m36Var.d = d3;
            }
            if (m36Var.e <= d4) {
                m36Var.e = d4;
            }
        }
        return m36Var;
    }

    public static jia b(ArrayList arrayList) {
        jia jiaVar = new jia(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            jia jiaVar2 = (jia) arrayList.get(i);
            jiaVar.a += jiaVar2.a;
            jiaVar.b += jiaVar2.b;
        }
        jiaVar.a /= arrayList.size();
        jiaVar.b /= arrayList.size();
        return jiaVar;
    }

    public static double d(ArrayList arrayList, jia jiaVar, ArrayList arrayList2, double d) {
        jia jiaVar2 = jiaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            jia jiaVar3 = (jia) arrayList.get(i);
            double d3 = jiaVar3.a;
            double d4 = cos;
            double d5 = jiaVar2.a;
            double d6 = d3 - d5;
            double d7 = jiaVar3.b;
            double d8 = jiaVar2.b;
            double d9 = d7 - d8;
            d2 += ((jia) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            jiaVar2 = jiaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            jia jiaVar = (jia) arrayList.get(max - 1);
            jia jiaVar2 = (jia) arrayList.get(max);
            int i2 = max + 1;
            jia jiaVar3 = (jia) arrayList.get(i2);
            jiaVar.getClass();
            double a = jiaVar.a(jiaVar2.a, jiaVar2.b);
            double a2 = jiaVar.a(jiaVar3.a, jiaVar3.b);
            double a3 = jiaVar2.a(jiaVar3.a, jiaVar3.b);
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
            jia jiaVar = (jia) arrayList.get(i);
            arrayList2.add(new jia(jiaVar.a, jiaVar.b));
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
