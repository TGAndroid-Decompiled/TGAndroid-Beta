package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class jq3 extends qa9 {
    public final trb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final lo8 h;
    public int n;
    public eq3 r;
    public final boolean s;

    public jq3(int i, trb trbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = trbVar;
        lo8 lo8Var = new lo8(xrb.Ck, xrb.Dk, xrb.Ek, xrb.Fk, trbVar);
        this.h = lo8Var;
        lo8Var.o = 0.0f;
        lo8Var.p = 0.0f;
        lo8Var.q = 1.0f;
        ef7 s1 = ef7.s1(i);
        String M0 = xd6.M0(2131749125, null);
        gr grVar = s1.l4;
        arrayList.add(new kq3(grVar.u3.f(), grVar.v3.f(), M0, xd6.a0(null, null, 2131749126, Integer.valueOf(grVar.v3.f()))));
        String M02 = xd6.M0(2131746967, null);
        ns2 ns2Var = grVar.n1;
        arrayList.add(new kq3(grVar.m1.f(), ns2Var.f(), M02, xd6.a0(null, null, 2131746968, Integer.valueOf(ns2Var.f()))));
        String M03 = xd6.M0(2131746308, null);
        ns2 ns2Var2 = grVar.o1;
        arrayList.add(new kq3(grVar.q3.f(), ns2Var2.f(), M03, xd6.a0(null, null, 2131746309, Integer.valueOf(ns2Var2.f()))));
        String M04 = xd6.M0(2131745622, null);
        ns2 ns2Var3 = grVar.d1;
        arrayList.add(new kq3(grVar.c1.f(), ns2Var3.f(), M04, xd6.a0(null, null, 2131745623, Integer.valueOf(ns2Var3.f()))));
        String M05 = xd6.M0(2131750796, null);
        ns2 ns2Var4 = grVar.f1;
        arrayList.add(new kq3(grVar.e1.f(), ns2Var4.f(), M05, xd6.a0(null, null, 2131750797, Integer.valueOf(ns2Var4.f()))));
        arrayList.add(new kq3(grVar.t1.f(), grVar.u1.f(), xd6.M0(2131753704, null), xd6.a0(null, null, 2131753705, Integer.valueOf(ns2Var4.f()))));
        arrayList.add(new kq3(grVar.p1.f(), grVar.q1.f(), xd6.M0(2131752527, null), xd6.a0(null, null, 2131752528, Integer.valueOf(ns2Var4.f()))));
        String M06 = xd6.M0(2131750563, null);
        ns2 ns2Var5 = grVar.j1;
        arrayList.add(new kq3(grVar.i1.f(), ns2Var5.f(), M06, xd6.a0(null, null, 2131750564, Integer.valueOf(ns2Var5.f()))));
        String M07 = xd6.M0(2131752172, null);
        ns2 ns2Var6 = grVar.l1;
        arrayList.add(new kq3(grVar.k1.f(), ns2Var6.f(), M07, xd6.a0(null, null, 2131752173, Integer.valueOf(ns2Var6.f()))));
        arrayList.add(new kq3(3, 4, xd6.M0(2131751767, null), xd6.a0(null, null, 2131751768, 4)));
        String M08 = xd6.M0(2131745035, null);
        ns2 ns2Var7 = grVar.a2;
        arrayList.add(new kq3(grVar.Z1.f(), ns2Var7.f(), M08, xd6.a0(null, null, 2131745036, Integer.valueOf(ns2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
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
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            lq3 lq3Var = (lq3) ub9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            lq3Var.a((kq3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = lq3Var.c;
            limitPreviewView.G = ((kq3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        bl4 bl4Var;
        Context context = viewGroup.getContext();
        trb trbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? lq3Var = new lq3(context, trbVar);
                eq3 eq3Var = this.r;
                LimitPreviewView limitPreviewView = lq3Var.c;
                limitPreviewView.setParentViewForGradien(eq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                bl4Var = lq3Var;
            } else {
                bl4Var = new bl4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = jl9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(mo8.c(context.getDrawable(2131232490), mo8.d().a));
            i2.addView(imageView, rwe.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(xd6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            vsb.X(textView, xrb.G6, trbVar);
            textView.setTypeface(hl.o());
            i2.addView(textView, rwe.e(-2, -2, 16));
            b6Var.addView(i2, rwe.e(-2, -2, 17));
            bl4Var = b6Var;
        } else {
            bl4Var = new bl4(context, 64, (byte) 0);
        }
        return uv6.h(bl4Var, bl4Var, -1, -2);
    }
}
