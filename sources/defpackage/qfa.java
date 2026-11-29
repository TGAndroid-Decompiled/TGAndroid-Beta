package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qfa {
    public static final bq3 m = new bq3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public gl3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public nfa l;

    public static m16 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((ofa) arrayList.get(0)).a;
        double d2 = ((ofa) arrayList.get(0)).b;
        m16 m16Var = new m16((byte) 1);
        m16Var.b = d;
        m16Var.c = d2;
        m16Var.d = d;
        m16Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            ofa ofaVar = (ofa) arrayList.get(i);
            double d3 = ofaVar.a;
            double d4 = ofaVar.b;
            if (m16Var.b >= d3) {
                m16Var.b = d3;
            }
            if (m16Var.c >= d4) {
                m16Var.c = d4;
            }
            if (m16Var.d <= d3) {
                m16Var.d = d3;
            }
            if (m16Var.e <= d4) {
                m16Var.e = d4;
            }
        }
        return m16Var;
    }

    public static ofa b(ArrayList arrayList) {
        ofa ofaVar = new ofa(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            ofa ofaVar2 = (ofa) arrayList.get(i);
            ofaVar.a += ofaVar2.a;
            ofaVar.b += ofaVar2.b;
        }
        ofaVar.a /= arrayList.size();
        ofaVar.b /= arrayList.size();
        return ofaVar;
    }

    public static double d(ArrayList arrayList, ofa ofaVar, ArrayList arrayList2, double d) {
        ofa ofaVar2 = ofaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            ofa ofaVar3 = (ofa) arrayList.get(i);
            double d3 = ofaVar3.a;
            double d4 = cos;
            double d5 = ofaVar2.a;
            double d6 = d3 - d5;
            double d7 = ofaVar3.b;
            double d8 = ofaVar2.b;
            double d9 = d7 - d8;
            d2 += ((ofa) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            ofaVar2 = ofaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            ofa ofaVar = (ofa) arrayList.get(max - 1);
            ofa ofaVar2 = (ofa) arrayList.get(max);
            int i2 = max + 1;
            ofa ofaVar3 = (ofa) arrayList.get(i2);
            ofaVar.getClass();
            double a = ofaVar.a(ofaVar2.a, ofaVar2.b);
            double a2 = ofaVar.a(ofaVar3.a, ofaVar3.b);
            double a3 = ofaVar2.a(ofaVar3.a, ofaVar3.b);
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
            ofa ofaVar = (ofa) arrayList.get(i);
            arrayList2.add(new ofa(ofaVar.a, ofaVar.b));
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
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new oi((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
