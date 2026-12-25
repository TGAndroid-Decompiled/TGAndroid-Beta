package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class rw3 extends tn9 {
    public final z6c c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final d19 h;
    public int n;
    public mw3 r;
    public final boolean s;

    public rw3(int i, z6c z6cVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = z6cVar;
        d19 d19Var = new d19(d7c.uk, d7c.vk, d7c.wk, d7c.xk, z6cVar);
        this.h = d19Var;
        d19Var.o = 0.0f;
        d19Var.p = 0.0f;
        d19Var.q = 1.0f;
        cq7 w1 = cq7.w1(i);
        String M0 = uo6.M0(2131749021, null);
        ht htVar = w1.r4;
        arrayList.add(new sw3(htVar.A3.f(), htVar.B3.f(), M0, uo6.a0(null, null, 2131749022, Integer.valueOf(htVar.B3.f()))));
        String M02 = uo6.M0(2131746812, null);
        ax2 ax2Var = htVar.t1;
        arrayList.add(new sw3(htVar.s1.f(), ax2Var.f(), M02, uo6.a0(null, null, 2131746813, Integer.valueOf(ax2Var.f()))));
        String M03 = uo6.M0(2131746153, null);
        ax2 ax2Var2 = htVar.u1;
        arrayList.add(new sw3(htVar.w3.f(), ax2Var2.f(), M03, uo6.a0(null, null, 2131746154, Integer.valueOf(ax2Var2.f()))));
        String M04 = uo6.M0(2131745464, null);
        ax2 ax2Var3 = htVar.j1;
        arrayList.add(new sw3(htVar.i1.f(), ax2Var3.f(), M04, uo6.a0(null, null, 2131745465, Integer.valueOf(ax2Var3.f()))));
        String M05 = uo6.M0(2131750762, null);
        ax2 ax2Var4 = htVar.l1;
        arrayList.add(new sw3(htVar.k1.f(), ax2Var4.f(), M05, uo6.a0(null, null, 2131750763, Integer.valueOf(ax2Var4.f()))));
        arrayList.add(new sw3(htVar.z1.f(), htVar.A1.f(), uo6.M0(2131753673, null), uo6.a0(null, null, 2131753674, Integer.valueOf(ax2Var4.f()))));
        arrayList.add(new sw3(htVar.v1.f(), htVar.w1.f(), uo6.M0(2131752497, null), uo6.a0(null, null, 2131752498, Integer.valueOf(ax2Var4.f()))));
        String M06 = uo6.M0(2131750529, null);
        ax2 ax2Var5 = htVar.p1;
        arrayList.add(new sw3(htVar.o1.f(), ax2Var5.f(), M06, uo6.a0(null, null, 2131750530, Integer.valueOf(ax2Var5.f()))));
        String M07 = uo6.M0(2131752139, null);
        ax2 ax2Var6 = htVar.r1;
        arrayList.add(new sw3(htVar.q1.f(), ax2Var6.f(), M07, uo6.a0(null, null, 2131752140, Integer.valueOf(ax2Var6.f()))));
        arrayList.add(new sw3(3, 4, uo6.M0(2131751733, null), uo6.a0(null, null, 2131751734, 4)));
        String M08 = uo6.M0(2131744842, null);
        ax2 ax2Var7 = htVar.g2;
        arrayList.add(new sw3(htVar.f2.f(), ax2Var7.f(), M08, uo6.a0(null, null, 2131744843, Integer.valueOf(ax2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            tw3 tw3Var = (tw3) vo9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            tw3Var.a((sw3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = tw3Var.c;
            limitPreviewView.J = ((sw3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        us4 us4Var;
        Context context = viewGroup.getContext();
        z6c z6cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? tw3Var = new tw3(context, z6cVar);
                mw3 mw3Var = this.r;
                LimitPreviewView limitPreviewView = tw3Var.c;
                limitPreviewView.setParentViewForGradien(mw3Var);
                limitPreviewView.setStaticGradinet(this.h);
                us4Var = tw3Var;
            } else {
                us4Var = new us4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = hd9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(e19.c(context.getDrawable(2131232502), e19.d().a));
            j.addView(imageView, eff.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(uo6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            f8c.X(textView, d7c.A6, z6cVar);
            textView.setTypeface(cn.o());
            j.addView(textView, eff.e(-2, -2, 16));
            b6Var.addView(j, eff.e(-2, -2, 17));
            us4Var = b6Var;
        } else {
            us4Var = new us4(context, 64, (byte) 0);
        }
        return jz6.h(us4Var, us4Var, -1, -2);
    }
}
