package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qga {
    public static final hp3 m = new hp3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public lk3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public nga l;

    public static u16 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((oga) arrayList.get(0)).a;
        double d2 = ((oga) arrayList.get(0)).b;
        u16 u16Var = new u16((byte) 1);
        u16Var.b = d;
        u16Var.c = d2;
        u16Var.d = d;
        u16Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            oga ogaVar = (oga) arrayList.get(i);
            double d3 = ogaVar.a;
            double d4 = ogaVar.b;
            if (u16Var.b >= d3) {
                u16Var.b = d3;
            }
            if (u16Var.c >= d4) {
                u16Var.c = d4;
            }
            if (u16Var.d <= d3) {
                u16Var.d = d3;
            }
            if (u16Var.e <= d4) {
                u16Var.e = d4;
            }
        }
        return u16Var;
    }

    public static oga b(ArrayList arrayList) {
        oga ogaVar = new oga(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            oga ogaVar2 = (oga) arrayList.get(i);
            ogaVar.a += ogaVar2.a;
            ogaVar.b += ogaVar2.b;
        }
        ogaVar.a /= arrayList.size();
        ogaVar.b /= arrayList.size();
        return ogaVar;
    }

    public static double d(ArrayList arrayList, oga ogaVar, ArrayList arrayList2, double d) {
        oga ogaVar2 = ogaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            oga ogaVar3 = (oga) arrayList.get(i);
            double d3 = ogaVar3.a;
            double d4 = cos;
            double d5 = ogaVar2.a;
            double d6 = d3 - d5;
            double d7 = ogaVar3.b;
            double d8 = ogaVar2.b;
            double d9 = d7 - d8;
            d2 += ((oga) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            ogaVar2 = ogaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            oga ogaVar = (oga) arrayList.get(max - 1);
            oga ogaVar2 = (oga) arrayList.get(max);
            int i2 = max + 1;
            oga ogaVar3 = (oga) arrayList.get(i2);
            ogaVar.getClass();
            double a = ogaVar.a(ogaVar2.a, ogaVar2.b);
            double a2 = ogaVar.a(ogaVar3.a, ogaVar3.b);
            double a3 = ogaVar2.a(ogaVar3.a, ogaVar3.b);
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
            oga ogaVar = (oga) arrayList.get(i);
            arrayList2.add(new oga(ogaVar.a, ogaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new oh((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
