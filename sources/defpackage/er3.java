package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class er3 extends sb9 {
    public final ysb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final qp8 h;
    public int n;
    public zq3 r;
    public final boolean s;

    public er3(int i, ysb ysbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = ysbVar;
        qp8 qp8Var = new qp8(ctb.Ck, ctb.Dk, ctb.Ek, ctb.Fk, ysbVar);
        this.h = qp8Var;
        qp8Var.o = 0.0f;
        qp8Var.p = 0.0f;
        qp8Var.q = 1.0f;
        fg7 s1 = fg7.s1(i);
        String M0 = ve6.M0(2131749125, null);
        fr frVar = s1.l4;
        arrayList.add(new fr3(frVar.u3.f(), frVar.v3.f(), M0, ve6.a0(null, null, 2131749126, Integer.valueOf(frVar.v3.f()))));
        String M02 = ve6.M0(2131746967, null);
        gt2 gt2Var = frVar.n1;
        arrayList.add(new fr3(frVar.m1.f(), gt2Var.f(), M02, ve6.a0(null, null, 2131746968, Integer.valueOf(gt2Var.f()))));
        String M03 = ve6.M0(2131746308, null);
        gt2 gt2Var2 = frVar.o1;
        arrayList.add(new fr3(frVar.q3.f(), gt2Var2.f(), M03, ve6.a0(null, null, 2131746309, Integer.valueOf(gt2Var2.f()))));
        String M04 = ve6.M0(2131745622, null);
        gt2 gt2Var3 = frVar.d1;
        arrayList.add(new fr3(frVar.c1.f(), gt2Var3.f(), M04, ve6.a0(null, null, 2131745623, Integer.valueOf(gt2Var3.f()))));
        String M05 = ve6.M0(2131750796, null);
        gt2 gt2Var4 = frVar.f1;
        arrayList.add(new fr3(frVar.e1.f(), gt2Var4.f(), M05, ve6.a0(null, null, 2131750797, Integer.valueOf(gt2Var4.f()))));
        arrayList.add(new fr3(frVar.t1.f(), frVar.u1.f(), ve6.M0(2131753704, null), ve6.a0(null, null, 2131753705, Integer.valueOf(gt2Var4.f()))));
        arrayList.add(new fr3(frVar.p1.f(), frVar.q1.f(), ve6.M0(2131752527, null), ve6.a0(null, null, 2131752528, Integer.valueOf(gt2Var4.f()))));
        String M06 = ve6.M0(2131750563, null);
        gt2 gt2Var5 = frVar.j1;
        arrayList.add(new fr3(frVar.i1.f(), gt2Var5.f(), M06, ve6.a0(null, null, 2131750564, Integer.valueOf(gt2Var5.f()))));
        String M07 = ve6.M0(2131752172, null);
        gt2 gt2Var6 = frVar.l1;
        arrayList.add(new fr3(frVar.k1.f(), gt2Var6.f(), M07, ve6.a0(null, null, 2131752173, Integer.valueOf(gt2Var6.f()))));
        arrayList.add(new fr3(3, 4, ve6.M0(2131751767, null), ve6.a0(null, null, 2131751768, 4)));
        String M08 = ve6.M0(2131745035, null);
        gt2 gt2Var7 = frVar.a2;
        arrayList.add(new fr3(frVar.Z1.f(), gt2Var7.f(), M08, ve6.a0(null, null, 2131745036, Integer.valueOf(gt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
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
    public final void t(yc9 yc9Var, int i) {
        if (yc9Var.f == 0) {
            gr3 gr3Var = (gr3) yc9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            gr3Var.a((fr3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = gr3Var.c;
            limitPreviewView.G = ((fr3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        zl4 zl4Var;
        Context context = viewGroup.getContext();
        ysb ysbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? gr3Var = new gr3(context, ysbVar);
                zq3 zq3Var = this.r;
                LimitPreviewView limitPreviewView = gr3Var.c;
                limitPreviewView.setParentViewForGradien(zq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                zl4Var = gr3Var;
            } else {
                zl4Var = new zl4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = mm9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(rp8.c(context.getDrawable(2131232490), rp8.d().a));
            i2.addView(imageView, uxe.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(ve6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            aub.X(textView, ctb.G6, ysbVar);
            textView.setTypeface(gl.o());
            i2.addView(textView, uxe.e(-2, -2, 16));
            b6Var.addView(i2, uxe.e(-2, -2, 17));
            zl4Var = b6Var;
        } else {
            zl4Var = new zl4(context, 64, (byte) 0);
        }
        return sw6.h(zl4Var, zl4Var, -1, -2);
    }
}
