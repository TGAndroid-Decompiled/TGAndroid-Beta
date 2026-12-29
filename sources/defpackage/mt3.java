package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class mt3 extends bh9 {
    public final ule c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final gv8 h;
    public int n;
    public ht3 r;
    public final boolean s;

    public mt3(int i, ule uleVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = uleVar;
        gv8 gv8Var = new gv8(yle.uk, yle.vk, yle.wk, yle.xk, uleVar);
        this.h = gv8Var;
        gv8Var.o = 0.0f;
        gv8Var.p = 0.0f;
        gv8Var.q = 1.0f;
        mk7 w1 = mk7.w1(i);
        String M0 = fj6.M0(2131749021, null);
        ss ssVar = w1.r4;
        arrayList.add(new nt3(ssVar.D3.f(), ssVar.E3.f(), M0, fj6.a0(null, null, 2131749022, Integer.valueOf(ssVar.E3.f()))));
        String M02 = fj6.M0(2131746779, null);
        gu2 gu2Var = ssVar.w1;
        arrayList.add(new nt3(ssVar.v1.f(), gu2Var.f(), M02, fj6.a0(null, null, 2131746780, Integer.valueOf(gu2Var.f()))));
        String M03 = fj6.M0(2131746120, null);
        gu2 gu2Var2 = ssVar.x1;
        arrayList.add(new nt3(ssVar.z3.f(), gu2Var2.f(), M03, fj6.a0(null, null, 2131746121, Integer.valueOf(gu2Var2.f()))));
        String M04 = fj6.M0(2131745431, null);
        gu2 gu2Var3 = ssVar.m1;
        arrayList.add(new nt3(ssVar.l1.f(), gu2Var3.f(), M04, fj6.a0(null, null, 2131745432, Integer.valueOf(gu2Var3.f()))));
        String M05 = fj6.M0(2131750762, null);
        gu2 gu2Var4 = ssVar.o1;
        arrayList.add(new nt3(ssVar.n1.f(), gu2Var4.f(), M05, fj6.a0(null, null, 2131750763, Integer.valueOf(gu2Var4.f()))));
        arrayList.add(new nt3(ssVar.C1.f(), ssVar.D1.f(), fj6.M0(2131753673, null), fj6.a0(null, null, 2131753674, Integer.valueOf(gu2Var4.f()))));
        arrayList.add(new nt3(ssVar.y1.f(), ssVar.z1.f(), fj6.M0(2131752497, null), fj6.a0(null, null, 2131752498, Integer.valueOf(gu2Var4.f()))));
        String M06 = fj6.M0(2131750529, null);
        gu2 gu2Var5 = ssVar.s1;
        arrayList.add(new nt3(ssVar.r1.f(), gu2Var5.f(), M06, fj6.a0(null, null, 2131750530, Integer.valueOf(gu2Var5.f()))));
        String M07 = fj6.M0(2131752139, null);
        gu2 gu2Var6 = ssVar.u1;
        arrayList.add(new nt3(ssVar.t1.f(), gu2Var6.f(), M07, fj6.a0(null, null, 2131752140, Integer.valueOf(gu2Var6.f()))));
        arrayList.add(new nt3(3, 4, fj6.M0(2131751733, null), fj6.a0(null, null, 2131751734, 4)));
        String M08 = fj6.M0(2131744809, null);
        gu2 gu2Var7 = ssVar.j2;
        arrayList.add(new nt3(ssVar.i2.f(), gu2Var7.f(), M08, fj6.a0(null, null, 2131744810, Integer.valueOf(gu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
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
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            ot3 ot3Var = (ot3) ci9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            ot3Var.a((nt3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = ot3Var.c;
            limitPreviewView.J = ((nt3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        to4 to4Var;
        Context context = viewGroup.getContext();
        ule uleVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? ot3Var = new ot3(context, uleVar);
                ht3 ht3Var = this.r;
                LimitPreviewView limitPreviewView = ot3Var.c;
                limitPreviewView.setParentViewForGradien(ht3Var);
                limitPreviewView.setStaticGradinet(this.h);
                to4Var = ot3Var;
            } else {
                to4Var = new to4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? a6Var = new a6(context, (byte) 14);
            LinearLayout j = y69.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(hv8.c(context.getDrawable(2131232502), hv8.d().a));
            j.addView(imageView, euh.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(fj6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            ane.X(textView, yle.A6, uleVar);
            textView.setTypeface(nm.o());
            j.addView(textView, euh.e(-2, -2, 16));
            a6Var.addView(j, euh.e(-2, -2, 17));
            to4Var = a6Var;
        } else {
            to4Var = new to4(context, 64, (byte) 0);
        }
        return zt6.i(to4Var, to4Var, -1, -2);
    }
}
