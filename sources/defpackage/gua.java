package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gua {
    public static final ju3 m = new ju3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public gp3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public dua l;

    public static kb6 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((eua) arrayList.get(0)).a;
        double d2 = ((eua) arrayList.get(0)).b;
        kb6 kb6Var = new kb6((byte) 1);
        kb6Var.b = d;
        kb6Var.c = d2;
        kb6Var.d = d;
        kb6Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            eua euaVar = (eua) arrayList.get(i);
            double d3 = euaVar.a;
            double d4 = euaVar.b;
            if (kb6Var.b >= d3) {
                kb6Var.b = d3;
            }
            if (kb6Var.c >= d4) {
                kb6Var.c = d4;
            }
            if (kb6Var.d <= d3) {
                kb6Var.d = d3;
            }
            if (kb6Var.e <= d4) {
                kb6Var.e = d4;
            }
        }
        return kb6Var;
    }

    public static eua b(ArrayList arrayList) {
        eua euaVar = new eua(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            eua euaVar2 = (eua) arrayList.get(i);
            euaVar.a += euaVar2.a;
            euaVar.b += euaVar2.b;
        }
        euaVar.a /= arrayList.size();
        euaVar.b /= arrayList.size();
        return euaVar;
    }

    public static double d(ArrayList arrayList, eua euaVar, ArrayList arrayList2, double d) {
        eua euaVar2 = euaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            eua euaVar3 = (eua) arrayList.get(i);
            double d3 = euaVar3.a;
            double d4 = cos;
            double d5 = euaVar2.a;
            double d6 = d3 - d5;
            double d7 = euaVar3.b;
            double d8 = euaVar2.b;
            double d9 = d7 - d8;
            d2 += ((eua) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            euaVar2 = euaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            eua euaVar = (eua) arrayList.get(max - 1);
            eua euaVar2 = (eua) arrayList.get(max);
            int i2 = max + 1;
            eua euaVar3 = (eua) arrayList.get(i2);
            euaVar.getClass();
            double a = euaVar.a(euaVar2.a, euaVar2.b);
            double a2 = euaVar.a(euaVar3.a, euaVar3.b);
            double a3 = euaVar2.a(euaVar3.a, euaVar3.b);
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
            eua euaVar = (eua) arrayList.get(i);
            arrayList2.add(new eua(euaVar.a, euaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ji((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
