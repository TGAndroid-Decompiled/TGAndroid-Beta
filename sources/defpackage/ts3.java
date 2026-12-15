package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ts3 extends zf9 {
    public final rxb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final rt8 h;
    public int n;
    public os3 r;
    public final boolean s;

    public ts3(int i, rxb rxbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = rxbVar;
        rt8 rt8Var = new rt8(vxb.uk, vxb.vk, vxb.wk, vxb.xk, rxbVar);
        this.h = rt8Var;
        rt8Var.o = 0.0f;
        rt8Var.p = 0.0f;
        rt8Var.q = 1.0f;
        ij7 s1 = ij7.s1(i);
        String M0 = fi6.M0(2131749100, null);
        gs gsVar = s1.n4;
        arrayList.add(new us3(gsVar.u3.f(), gsVar.v3.f(), M0, fi6.a0(null, null, 2131749101, Integer.valueOf(gsVar.v3.f()))));
        String M02 = fi6.M0(2131746890, null);
        su2 su2Var = gsVar.n1;
        arrayList.add(new us3(gsVar.m1.f(), su2Var.f(), M02, fi6.a0(null, null, 2131746891, Integer.valueOf(su2Var.f()))));
        String M03 = fi6.M0(2131746231, null);
        su2 su2Var2 = gsVar.o1;
        arrayList.add(new us3(gsVar.q3.f(), su2Var2.f(), M03, fi6.a0(null, null, 2131746232, Integer.valueOf(su2Var2.f()))));
        String M04 = fi6.M0(2131745542, null);
        su2 su2Var3 = gsVar.d1;
        arrayList.add(new us3(gsVar.c1.f(), su2Var3.f(), M04, fi6.a0(null, null, 2131745543, Integer.valueOf(su2Var3.f()))));
        String M05 = fi6.M0(2131750798, null);
        su2 su2Var4 = gsVar.f1;
        arrayList.add(new us3(gsVar.e1.f(), su2Var4.f(), M05, fi6.a0(null, null, 2131750799, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new us3(gsVar.t1.f(), gsVar.u1.f(), fi6.M0(2131753705, null), fi6.a0(null, null, 2131753706, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new us3(gsVar.p1.f(), gsVar.q1.f(), fi6.M0(2131752529, null), fi6.a0(null, null, 2131752530, Integer.valueOf(su2Var4.f()))));
        String M06 = fi6.M0(2131750565, null);
        su2 su2Var5 = gsVar.j1;
        arrayList.add(new us3(gsVar.i1.f(), su2Var5.f(), M06, fi6.a0(null, null, 2131750566, Integer.valueOf(su2Var5.f()))));
        String M07 = fi6.M0(2131752174, null);
        su2 su2Var6 = gsVar.l1;
        arrayList.add(new us3(gsVar.k1.f(), su2Var6.f(), M07, fi6.a0(null, null, 2131752175, Integer.valueOf(su2Var6.f()))));
        arrayList.add(new us3(3, 4, fi6.M0(2131751769, null), fi6.a0(null, null, 2131751770, 4)));
        String M08 = fi6.M0(2131744949, null);
        su2 su2Var7 = gsVar.a2;
        arrayList.add(new us3(gsVar.Z1.f(), su2Var7.f(), M08, fi6.a0(null, null, 2131744950, Integer.valueOf(su2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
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
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f == 0) {
            vs3 vs3Var = (vs3) bh9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            vs3Var.a((us3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = vs3Var.c;
            limitPreviewView.G = ((us3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        vn4 vn4Var;
        Context context = viewGroup.getContext();
        rxb rxbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? vs3Var = new vs3(context, rxbVar);
                os3 os3Var = this.r;
                LimitPreviewView limitPreviewView = vs3Var.c;
                limitPreviewView.setParentViewForGradien(os3Var);
                limitPreviewView.setStaticGradinet(this.h);
                vn4Var = vs3Var;
            } else {
                vn4Var = new vn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = ms9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(st8.c(context.getDrawable(2131232497), st8.d().a));
            i2.addView(imageView, x2f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(fi6.M0(2131751308, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            xyb.X(textView, vxb.A6, rxbVar);
            textView.setTypeface(bm.o());
            i2.addView(textView, x2f.e(-2, -2, 16));
            b6Var.addView(i2, x2f.e(-2, -2, 17));
            vn4Var = b6Var;
        } else {
            vn4Var = new vn4(context, 64, (byte) 0);
        }
        return a37.h(vn4Var, vn4Var, -1, -2);
    }
}
