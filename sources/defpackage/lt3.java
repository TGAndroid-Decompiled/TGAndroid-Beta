package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class lt3 extends jf9 {
    public final wie c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final ot8 h;
    public int n;
    public gt3 r;
    public final boolean s;

    public lt3(int i, wie wieVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = wieVar;
        ot8 ot8Var = new ot8(aje.uk, aje.vk, aje.wk, aje.xk, wieVar);
        this.h = ot8Var;
        ot8Var.o = 0.0f;
        ot8Var.p = 0.0f;
        ot8Var.q = 1.0f;
        gj7 w1 = gj7.w1(i);
        String M0 = ki6.M0(2131749021, null);
        ss ssVar = w1.r4;
        arrayList.add(new mt3(ssVar.B3.f(), ssVar.C3.f(), M0, ki6.a0(null, null, 2131749022, Integer.valueOf(ssVar.C3.f()))));
        String M02 = ki6.M0(2131746812, null);
        fu2 fu2Var = ssVar.u1;
        arrayList.add(new mt3(ssVar.t1.f(), fu2Var.f(), M02, ki6.a0(null, null, 2131746813, Integer.valueOf(fu2Var.f()))));
        String M03 = ki6.M0(2131746153, null);
        fu2 fu2Var2 = ssVar.v1;
        arrayList.add(new mt3(ssVar.x3.f(), fu2Var2.f(), M03, ki6.a0(null, null, 2131746154, Integer.valueOf(fu2Var2.f()))));
        String M04 = ki6.M0(2131745464, null);
        fu2 fu2Var3 = ssVar.k1;
        arrayList.add(new mt3(ssVar.j1.f(), fu2Var3.f(), M04, ki6.a0(null, null, 2131745465, Integer.valueOf(fu2Var3.f()))));
        String M05 = ki6.M0(2131750762, null);
        fu2 fu2Var4 = ssVar.m1;
        arrayList.add(new mt3(ssVar.l1.f(), fu2Var4.f(), M05, ki6.a0(null, null, 2131750763, Integer.valueOf(fu2Var4.f()))));
        arrayList.add(new mt3(ssVar.A1.f(), ssVar.B1.f(), ki6.M0(2131753673, null), ki6.a0(null, null, 2131753674, Integer.valueOf(fu2Var4.f()))));
        arrayList.add(new mt3(ssVar.w1.f(), ssVar.x1.f(), ki6.M0(2131752497, null), ki6.a0(null, null, 2131752498, Integer.valueOf(fu2Var4.f()))));
        String M06 = ki6.M0(2131750529, null);
        fu2 fu2Var5 = ssVar.q1;
        arrayList.add(new mt3(ssVar.p1.f(), fu2Var5.f(), M06, ki6.a0(null, null, 2131750530, Integer.valueOf(fu2Var5.f()))));
        String M07 = ki6.M0(2131752139, null);
        fu2 fu2Var6 = ssVar.s1;
        arrayList.add(new mt3(ssVar.r1.f(), fu2Var6.f(), M07, ki6.a0(null, null, 2131752140, Integer.valueOf(fu2Var6.f()))));
        arrayList.add(new mt3(3, 4, ki6.M0(2131751733, null), ki6.a0(null, null, 2131751734, 4)));
        String M08 = ki6.M0(2131744842, null);
        fu2 fu2Var7 = ssVar.h2;
        arrayList.add(new mt3(ssVar.g2.f(), fu2Var7.f(), M08, ki6.a0(null, null, 2131744843, Integer.valueOf(fu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            nt3 nt3Var = (nt3) kg9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            nt3Var.a((mt3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = nt3Var.c;
            limitPreviewView.J = ((mt3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        so4 so4Var;
        Context context = viewGroup.getContext();
        wie wieVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? nt3Var = new nt3(context, wieVar);
                gt3 gt3Var = this.r;
                LimitPreviewView limitPreviewView = nt3Var.c;
                limitPreviewView.setParentViewForGradien(gt3Var);
                limitPreviewView.setStaticGradinet(this.h);
                so4Var = nt3Var;
            } else {
                so4Var = new so4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? a6Var = new a6(context, (byte) 14);
            LinearLayout j = g59.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(pt8.c(context.getDrawable(2131232502), pt8.d().a));
            j.addView(imageView, nqh.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(ki6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            cke.X(textView, aje.A6, wieVar);
            textView.setTypeface(nm.o());
            j.addView(textView, nqh.e(-2, -2, 16));
            a6Var.addView(j, nqh.e(-2, -2, 17));
            so4Var = a6Var;
        } else {
            so4Var = new so4(context, 64, (byte) 0);
        }
        return ss6.i(so4Var, so4Var, -1, -2);
    }
}
