package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class gq3 extends k99 {
    public final kqb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final dn8 h;
    public int n;
    public bq3 r;
    public final boolean s;

    public gq3(int i, kqb kqbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = kqbVar;
        dn8 dn8Var = new dn8(pqb.Ck, pqb.Dk, pqb.Ek, pqb.Fk, kqbVar);
        this.h = dn8Var;
        dn8Var.o = 0.0f;
        dn8Var.p = 0.0f;
        dn8Var.q = 1.0f;
        ce7 s1 = ce7.s1(i);
        String M0 = sc6.M0(2131749125, null);
        gr grVar = s1.l4;
        arrayList.add(new hq3(grVar.t3.f(), grVar.u3.f(), M0, sc6.a0(null, null, 2131749126, Integer.valueOf(grVar.u3.f()))));
        String M02 = sc6.M0(2131746967, null);
        ms2 ms2Var = grVar.m1;
        arrayList.add(new hq3(grVar.l1.f(), ms2Var.f(), M02, sc6.a0(null, null, 2131746968, Integer.valueOf(ms2Var.f()))));
        String M03 = sc6.M0(2131746308, null);
        ms2 ms2Var2 = grVar.n1;
        arrayList.add(new hq3(grVar.p3.f(), ms2Var2.f(), M03, sc6.a0(null, null, 2131746309, Integer.valueOf(ms2Var2.f()))));
        String M04 = sc6.M0(2131745622, null);
        ms2 ms2Var3 = grVar.c1;
        arrayList.add(new hq3(grVar.b1.f(), ms2Var3.f(), M04, sc6.a0(null, null, 2131745623, Integer.valueOf(ms2Var3.f()))));
        String M05 = sc6.M0(2131750796, null);
        ms2 ms2Var4 = grVar.e1;
        arrayList.add(new hq3(grVar.d1.f(), ms2Var4.f(), M05, sc6.a0(null, null, 2131750797, Integer.valueOf(ms2Var4.f()))));
        arrayList.add(new hq3(grVar.s1.f(), grVar.t1.f(), sc6.M0(2131753704, null), sc6.a0(null, null, 2131753705, Integer.valueOf(ms2Var4.f()))));
        arrayList.add(new hq3(grVar.o1.f(), grVar.p1.f(), sc6.M0(2131752527, null), sc6.a0(null, null, 2131752528, Integer.valueOf(ms2Var4.f()))));
        String M06 = sc6.M0(2131750563, null);
        ms2 ms2Var5 = grVar.i1;
        arrayList.add(new hq3(grVar.h1.f(), ms2Var5.f(), M06, sc6.a0(null, null, 2131750564, Integer.valueOf(ms2Var5.f()))));
        String M07 = sc6.M0(2131752172, null);
        ms2 ms2Var6 = grVar.k1;
        arrayList.add(new hq3(grVar.j1.f(), ms2Var6.f(), M07, sc6.a0(null, null, 2131752173, Integer.valueOf(ms2Var6.f()))));
        arrayList.add(new hq3(3, 4, sc6.M0(2131751767, null), sc6.a0(null, null, 2131751768, 4)));
        String M08 = sc6.M0(2131745035, null);
        ms2 ms2Var7 = grVar.Z1;
        arrayList.add(new hq3(grVar.Y1.f(), ms2Var7.f(), M08, sc6.a0(null, null, 2131745036, Integer.valueOf(ms2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 0) {
            iq3 iq3Var = (iq3) na9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            iq3Var.a((hq3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = iq3Var.c;
            limitPreviewView.G = ((hq3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        wk4 wk4Var;
        Context context = viewGroup.getContext();
        kqb kqbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? iq3Var = new iq3(context, kqbVar);
                bq3 bq3Var = this.r;
                LimitPreviewView limitPreviewView = iq3Var.c;
                limitPreviewView.setParentViewForGradien(bq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                wk4Var = iq3Var;
            } else {
                wk4Var = new wk4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = ck9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(en8.c(context.getDrawable(2131232490), en8.d().a));
            j.addView(imageView, que.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(sc6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            nrb.X(textView, pqb.G6, kqbVar);
            textView.setTypeface(gl.o());
            j.addView(textView, que.e(-2, -2, 16));
            b6Var.addView(j, que.e(-2, -2, 17));
            wk4Var = b6Var;
        } else {
            wk4Var = new wk4(context, 64, (byte) 0);
        }
        return uv6.h(wk4Var, wk4Var, -1, -2);
    }
}
