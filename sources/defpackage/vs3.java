package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class vs3 extends cg9 {
    public final yxb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final ut8 h;
    public int n;
    public qs3 r;
    public final boolean s;

    public vs3(int i, yxb yxbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = yxbVar;
        ut8 ut8Var = new ut8(cyb.uk, cyb.vk, cyb.wk, cyb.xk, yxbVar);
        this.h = ut8Var;
        ut8Var.o = 0.0f;
        ut8Var.p = 0.0f;
        ut8Var.q = 1.0f;
        lj7 s1 = lj7.s1(i);
        String M0 = hi6.M0(2131749100, null);
        gs gsVar = s1.n4;
        arrayList.add(new ws3(gsVar.u3.f(), gsVar.v3.f(), M0, hi6.a0(null, null, 2131749101, Integer.valueOf(gsVar.v3.f()))));
        String M02 = hi6.M0(2131746890, null);
        su2 su2Var = gsVar.n1;
        arrayList.add(new ws3(gsVar.m1.f(), su2Var.f(), M02, hi6.a0(null, null, 2131746891, Integer.valueOf(su2Var.f()))));
        String M03 = hi6.M0(2131746231, null);
        su2 su2Var2 = gsVar.o1;
        arrayList.add(new ws3(gsVar.q3.f(), su2Var2.f(), M03, hi6.a0(null, null, 2131746232, Integer.valueOf(su2Var2.f()))));
        String M04 = hi6.M0(2131745542, null);
        su2 su2Var3 = gsVar.d1;
        arrayList.add(new ws3(gsVar.c1.f(), su2Var3.f(), M04, hi6.a0(null, null, 2131745543, Integer.valueOf(su2Var3.f()))));
        String M05 = hi6.M0(2131750798, null);
        su2 su2Var4 = gsVar.f1;
        arrayList.add(new ws3(gsVar.e1.f(), su2Var4.f(), M05, hi6.a0(null, null, 2131750799, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new ws3(gsVar.t1.f(), gsVar.u1.f(), hi6.M0(2131753705, null), hi6.a0(null, null, 2131753706, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new ws3(gsVar.p1.f(), gsVar.q1.f(), hi6.M0(2131752529, null), hi6.a0(null, null, 2131752530, Integer.valueOf(su2Var4.f()))));
        String M06 = hi6.M0(2131750565, null);
        su2 su2Var5 = gsVar.j1;
        arrayList.add(new ws3(gsVar.i1.f(), su2Var5.f(), M06, hi6.a0(null, null, 2131750566, Integer.valueOf(su2Var5.f()))));
        String M07 = hi6.M0(2131752174, null);
        su2 su2Var6 = gsVar.l1;
        arrayList.add(new ws3(gsVar.k1.f(), su2Var6.f(), M07, hi6.a0(null, null, 2131752175, Integer.valueOf(su2Var6.f()))));
        arrayList.add(new ws3(3, 4, hi6.M0(2131751769, null), hi6.a0(null, null, 2131751770, 4)));
        String M08 = hi6.M0(2131744949, null);
        su2 su2Var7 = gsVar.a2;
        arrayList.add(new ws3(gsVar.Z1.f(), su2Var7.f(), M08, hi6.a0(null, null, 2131744950, Integer.valueOf(su2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            xs3 xs3Var = (xs3) eh9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            xs3Var.a((ws3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = xs3Var.c;
            limitPreviewView.G = ((ws3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        xn4 xn4Var;
        Context context = viewGroup.getContext();
        yxb yxbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? xs3Var = new xs3(context, yxbVar);
                qs3 qs3Var = this.r;
                LimitPreviewView limitPreviewView = xs3Var.c;
                limitPreviewView.setParentViewForGradien(qs3Var);
                limitPreviewView.setStaticGradinet(this.h);
                xn4Var = xs3Var;
            } else {
                xn4Var = new xn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = ps9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(vt8.c(context.getDrawable(2131232497), vt8.d().a));
            i2.addView(imageView, h3f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(hi6.M0(2131751308, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            ezb.X(textView, cyb.A6, yxbVar);
            textView.setTypeface(bm.o());
            i2.addView(textView, h3f.e(-2, -2, 16));
            b6Var.addView(i2, h3f.e(-2, -2, 17));
            xn4Var = b6Var;
        } else {
            xn4Var = new xn4(context, 64, (byte) 0);
        }
        return d37.h(xn4Var, xn4Var, -1, -2);
    }
}
