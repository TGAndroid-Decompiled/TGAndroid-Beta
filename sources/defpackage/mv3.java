package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class mv3 extends an9 {
    public final f6c c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final p09 h;
    public int n;
    public hv3 r;
    public final boolean s;

    public mv3(int i, f6c f6cVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = f6cVar;
        p09 p09Var = new p09(j6c.uk, j6c.vk, j6c.wk, j6c.xk, f6cVar);
        this.h = p09Var;
        p09Var.o = 0.0f;
        p09Var.p = 0.0f;
        p09Var.q = 1.0f;
        ep7 s1 = ep7.s1(i);
        String M0 = on6.M0(2131749064, null);
        hs hsVar = s1.q4;
        arrayList.add(new nv3(hsVar.v3.f(), hsVar.w3.f(), M0, on6.a0(null, null, 2131749065, Integer.valueOf(hsVar.w3.f()))));
        String M02 = on6.M0(2131746854, null);
        zv2 zv2Var = hsVar.o1;
        arrayList.add(new nv3(hsVar.n1.f(), zv2Var.f(), M02, on6.a0(null, null, 2131746855, Integer.valueOf(zv2Var.f()))));
        String M03 = on6.M0(2131746195, null);
        zv2 zv2Var2 = hsVar.p1;
        arrayList.add(new nv3(hsVar.r3.f(), zv2Var2.f(), M03, on6.a0(null, null, 2131746196, Integer.valueOf(zv2Var2.f()))));
        String M04 = on6.M0(2131745506, null);
        zv2 zv2Var3 = hsVar.e1;
        arrayList.add(new nv3(hsVar.d1.f(), zv2Var3.f(), M04, on6.a0(null, null, 2131745507, Integer.valueOf(zv2Var3.f()))));
        String M05 = on6.M0(2131750798, null);
        zv2 zv2Var4 = hsVar.g1;
        arrayList.add(new nv3(hsVar.f1.f(), zv2Var4.f(), M05, on6.a0(null, null, 2131750799, Integer.valueOf(zv2Var4.f()))));
        arrayList.add(new nv3(hsVar.u1.f(), hsVar.v1.f(), on6.M0(2131753705, null), on6.a0(null, null, 2131753706, Integer.valueOf(zv2Var4.f()))));
        arrayList.add(new nv3(hsVar.q1.f(), hsVar.r1.f(), on6.M0(2131752529, null), on6.a0(null, null, 2131752530, Integer.valueOf(zv2Var4.f()))));
        String M06 = on6.M0(2131750565, null);
        zv2 zv2Var5 = hsVar.k1;
        arrayList.add(new nv3(hsVar.j1.f(), zv2Var5.f(), M06, on6.a0(null, null, 2131750566, Integer.valueOf(zv2Var5.f()))));
        String M07 = on6.M0(2131752174, null);
        zv2 zv2Var6 = hsVar.m1;
        arrayList.add(new nv3(hsVar.l1.f(), zv2Var6.f(), M07, on6.a0(null, null, 2131752175, Integer.valueOf(zv2Var6.f()))));
        arrayList.add(new nv3(3, 4, on6.M0(2131751769, null), on6.a0(null, null, 2131751770, 4)));
        String M08 = on6.M0(2131744913, null);
        zv2 zv2Var7 = hsVar.b2;
        arrayList.add(new nv3(hsVar.a2.f(), zv2Var7.f(), M08, on6.a0(null, null, 2131744914, Integer.valueOf(zv2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(co9 co9Var, int i) {
        if (co9Var.f == 0) {
            ov3 ov3Var = (ov3) co9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            ov3Var.a((nv3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = ov3Var.c;
            limitPreviewView.J = ((nv3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        qr4 qr4Var;
        Context context = viewGroup.getContext();
        f6c f6cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? ov3Var = new ov3(context, f6cVar);
                hv3 hv3Var = this.r;
                LimitPreviewView limitPreviewView = ov3Var.c;
                limitPreviewView.setParentViewForGradien(hv3Var);
                limitPreviewView.setStaticGradinet(this.h);
                qr4Var = ov3Var;
            } else {
                qr4Var = new qr4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout k = le9.k(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(q09.c(context.getDrawable(2131232501), q09.d().a));
            k.addView(imageView, zdf.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(on6.M0(2131751308, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            m7c.X(textView, j6c.A6, f6cVar);
            textView.setTypeface(cm.o());
            k.addView(textView, zdf.e(-2, -2, 16));
            b6Var.addView(k, zdf.e(-2, -2, 17));
            qr4Var = b6Var;
        } else {
            qr4Var = new qr4(context, 64, (byte) 0);
        }
        return ny6.g(qr4Var, qr4Var, -1, -2);
    }
}
