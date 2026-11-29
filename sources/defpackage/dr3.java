package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class dr3 extends t99 {
    public final wqb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final mn8 h;
    public int n;
    public yq3 r;
    public final boolean s;

    public dr3(int i, wqb wqbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = wqbVar;
        mn8 mn8Var = new mn8(brb.Ck, brb.Dk, brb.Ek, brb.Fk, wqbVar);
        this.h = mn8Var;
        mn8Var.o = 0.0f;
        mn8Var.p = 0.0f;
        mn8Var.q = 1.0f;
        ye7 t1 = ye7.t1(i);
        String M0 = nd6.M0(2131749101, null);
        gs gsVar = t1.m4;
        arrayList.add(new er3(gsVar.t3.f(), gsVar.u3.f(), M0, nd6.a0(null, null, 2131749102, Integer.valueOf(gsVar.u3.f()))));
        String M02 = nd6.M0(2131746943, null);
        jt2 jt2Var = gsVar.m1;
        arrayList.add(new er3(gsVar.l1.f(), jt2Var.f(), M02, nd6.a0(null, null, 2131746944, Integer.valueOf(jt2Var.f()))));
        String M03 = nd6.M0(2131746284, null);
        jt2 jt2Var2 = gsVar.n1;
        arrayList.add(new er3(gsVar.p3.f(), jt2Var2.f(), M03, nd6.a0(null, null, 2131746285, Integer.valueOf(jt2Var2.f()))));
        String M04 = nd6.M0(2131745598, null);
        jt2 jt2Var3 = gsVar.c1;
        arrayList.add(new er3(gsVar.b1.f(), jt2Var3.f(), M04, nd6.a0(null, null, 2131745599, Integer.valueOf(jt2Var3.f()))));
        String M05 = nd6.M0(2131750772, null);
        jt2 jt2Var4 = gsVar.e1;
        arrayList.add(new er3(gsVar.d1.f(), jt2Var4.f(), M05, nd6.a0(null, null, 2131750773, Integer.valueOf(jt2Var4.f()))));
        arrayList.add(new er3(gsVar.s1.f(), gsVar.t1.f(), nd6.M0(2131753680, null), nd6.a0(null, null, 2131753681, Integer.valueOf(jt2Var4.f()))));
        arrayList.add(new er3(gsVar.o1.f(), gsVar.p1.f(), nd6.M0(2131752503, null), nd6.a0(null, null, 2131752504, Integer.valueOf(jt2Var4.f()))));
        String M06 = nd6.M0(2131750539, null);
        jt2 jt2Var5 = gsVar.i1;
        arrayList.add(new er3(gsVar.h1.f(), jt2Var5.f(), M06, nd6.a0(null, null, 2131750540, Integer.valueOf(jt2Var5.f()))));
        String M07 = nd6.M0(2131752148, null);
        jt2 jt2Var6 = gsVar.k1;
        arrayList.add(new er3(gsVar.j1.f(), jt2Var6.f(), M07, nd6.a0(null, null, 2131752149, Integer.valueOf(jt2Var6.f()))));
        arrayList.add(new er3(3, 4, nd6.M0(2131751743, null), nd6.a0(null, null, 2131751744, 4)));
        String M08 = nd6.M0(2131745011, null);
        jt2 jt2Var7 = gsVar.Z1;
        arrayList.add(new er3(gsVar.Y1.f(), jt2Var7.f(), M08, nd6.a0(null, null, 2131745012, Integer.valueOf(jt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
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
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            fr3 fr3Var = (fr3) xa9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            fr3Var.a((er3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = fr3Var.c;
            limitPreviewView.G = ((er3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        el4 el4Var;
        Context context = viewGroup.getContext();
        wqb wqbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? fr3Var = new fr3(context, wqbVar);
                yq3 yq3Var = this.r;
                LimitPreviewView limitPreviewView = fr3Var.c;
                limitPreviewView.setParentViewForGradien(yq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                el4Var = fr3Var;
            } else {
                el4Var = new el4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = mk9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(nn8.c(context.getDrawable(2131232488), nn8.d().a));
            j.addView(imageView, dve.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(nd6.M0(2131751282, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            asb.X(textView, brb.G6, wqbVar);
            textView.setTypeface(hm.o());
            j.addView(textView, dve.e(-2, -2, 16));
            b6Var.addView(j, dve.e(-2, -2, 17));
            el4Var = b6Var;
        } else {
            el4Var = new el4(context, 64, (byte) 0);
        }
        return ow6.h(el4Var, el4Var, -1, -2);
    }
}
