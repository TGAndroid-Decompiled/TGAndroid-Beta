package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class tw3 extends to9 {
    public final h8c c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final c29 h;
    public int n;
    public ow3 r;
    public final boolean s;

    public tw3(int i, h8c h8cVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = h8cVar;
        c29 c29Var = new c29(l8c.uk, l8c.vk, l8c.wk, l8c.xk, h8cVar);
        this.h = c29Var;
        c29Var.o = 0.0f;
        c29Var.p = 0.0f;
        c29Var.q = 1.0f;
        pq7 v1 = pq7.v1(i);
        String M0 = xo6.M0(2131749018, null);
        ht htVar = v1.r4;
        arrayList.add(new uw3(htVar.A3.f(), htVar.B3.f(), M0, xo6.a0(null, null, 2131749019, Integer.valueOf(htVar.B3.f()))));
        String M02 = xo6.M0(2131746809, null);
        cx2 cx2Var = htVar.t1;
        arrayList.add(new uw3(htVar.s1.f(), cx2Var.f(), M02, xo6.a0(null, null, 2131746810, Integer.valueOf(cx2Var.f()))));
        String M03 = xo6.M0(2131746150, null);
        cx2 cx2Var2 = htVar.u1;
        arrayList.add(new uw3(htVar.w3.f(), cx2Var2.f(), M03, xo6.a0(null, null, 2131746151, Integer.valueOf(cx2Var2.f()))));
        String M04 = xo6.M0(2131745461, null);
        cx2 cx2Var3 = htVar.j1;
        arrayList.add(new uw3(htVar.i1.f(), cx2Var3.f(), M04, xo6.a0(null, null, 2131745462, Integer.valueOf(cx2Var3.f()))));
        String M05 = xo6.M0(2131750762, null);
        cx2 cx2Var4 = htVar.l1;
        arrayList.add(new uw3(htVar.k1.f(), cx2Var4.f(), M05, xo6.a0(null, null, 2131750763, Integer.valueOf(cx2Var4.f()))));
        arrayList.add(new uw3(htVar.z1.f(), htVar.A1.f(), xo6.M0(2131753673, null), xo6.a0(null, null, 2131753674, Integer.valueOf(cx2Var4.f()))));
        arrayList.add(new uw3(htVar.v1.f(), htVar.w1.f(), xo6.M0(2131752497, null), xo6.a0(null, null, 2131752498, Integer.valueOf(cx2Var4.f()))));
        String M06 = xo6.M0(2131750529, null);
        cx2 cx2Var5 = htVar.p1;
        arrayList.add(new uw3(htVar.o1.f(), cx2Var5.f(), M06, xo6.a0(null, null, 2131750530, Integer.valueOf(cx2Var5.f()))));
        String M07 = xo6.M0(2131752139, null);
        cx2 cx2Var6 = htVar.r1;
        arrayList.add(new uw3(htVar.q1.f(), cx2Var6.f(), M07, xo6.a0(null, null, 2131752140, Integer.valueOf(cx2Var6.f()))));
        arrayList.add(new uw3(3, 4, xo6.M0(2131751733, null), xo6.a0(null, null, 2131751734, 4)));
        String M08 = xo6.M0(2131744839, null);
        cx2 cx2Var7 = htVar.g2;
        arrayList.add(new uw3(htVar.f2.f(), cx2Var7.f(), M08, xo6.a0(null, null, 2131744840, Integer.valueOf(cx2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 0) {
            vw3 vw3Var = (vw3) vp9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            vw3Var.a((uw3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = vw3Var.c;
            limitPreviewView.J = ((uw3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ws4 ws4Var;
        Context context = viewGroup.getContext();
        h8c h8cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? vw3Var = new vw3(context, h8cVar);
                ow3 ow3Var = this.r;
                LimitPreviewView limitPreviewView = vw3Var.c;
                limitPreviewView.setParentViewForGradien(ow3Var);
                limitPreviewView.setStaticGradinet(this.h);
                ws4Var = vw3Var;
            } else {
                ws4Var = new ws4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = dg9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(d29.c(context.getDrawable(2131232502), d29.d().a));
            j.addView(imageView, mgf.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(xo6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            n9c.X(textView, l8c.A6, h8cVar);
            textView.setTypeface(cn.o());
            j.addView(textView, mgf.e(-2, -2, 16));
            b6Var.addView(j, mgf.e(-2, -2, 17));
            ws4Var = b6Var;
        } else {
            ws4Var = new ws4(context, 64, (byte) 0);
        }
        return yz6.g(ws4Var, ws4Var, -1, -2);
    }
}
