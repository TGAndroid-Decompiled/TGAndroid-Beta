package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ds3 extends be9 {
    public final nvb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final wr8 h;
    public int n;
    public yr3 r;
    public final boolean s;

    public ds3(int i, nvb nvbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = nvbVar;
        wr8 wr8Var = new wr8(svb.Ak, svb.Bk, svb.Ck, svb.Dk, nvbVar);
        this.h = wr8Var;
        wr8Var.o = 0.0f;
        wr8Var.p = 0.0f;
        wr8Var.q = 1.0f;
        qh7 s1 = qh7.s1(i);
        String M0 = fg6.M0(2131749126, null);
        yr yrVar = s1.n4;
        arrayList.add(new es3(yrVar.w3.f(), yrVar.x3.f(), M0, fg6.a0(null, null, 2131749127, Integer.valueOf(yrVar.x3.f()))));
        String M02 = fg6.M0(2131746923, null);
        cu2 cu2Var = yrVar.p1;
        arrayList.add(new es3(yrVar.o1.f(), cu2Var.f(), M02, fg6.a0(null, null, 2131746924, Integer.valueOf(cu2Var.f()))));
        String M03 = fg6.M0(2131746264, null);
        cu2 cu2Var2 = yrVar.q1;
        arrayList.add(new es3(yrVar.s3.f(), cu2Var2.f(), M03, fg6.a0(null, null, 2131746265, Integer.valueOf(cu2Var2.f()))));
        String M04 = fg6.M0(2131745575, null);
        cu2 cu2Var3 = yrVar.f1;
        arrayList.add(new es3(yrVar.e1.f(), cu2Var3.f(), M04, fg6.a0(null, null, 2131745576, Integer.valueOf(cu2Var3.f()))));
        String M05 = fg6.M0(2131750797, null);
        cu2 cu2Var4 = yrVar.h1;
        arrayList.add(new es3(yrVar.g1.f(), cu2Var4.f(), M05, fg6.a0(null, null, 2131750798, Integer.valueOf(cu2Var4.f()))));
        arrayList.add(new es3(yrVar.v1.f(), yrVar.w1.f(), fg6.M0(2131753704, null), fg6.a0(null, null, 2131753705, Integer.valueOf(cu2Var4.f()))));
        arrayList.add(new es3(yrVar.r1.f(), yrVar.s1.f(), fg6.M0(2131752528, null), fg6.a0(null, null, 2131752529, Integer.valueOf(cu2Var4.f()))));
        String M06 = fg6.M0(2131750564, null);
        cu2 cu2Var5 = yrVar.l1;
        arrayList.add(new es3(yrVar.k1.f(), cu2Var5.f(), M06, fg6.a0(null, null, 2131750565, Integer.valueOf(cu2Var5.f()))));
        String M07 = fg6.M0(2131752173, null);
        cu2 cu2Var6 = yrVar.n1;
        arrayList.add(new es3(yrVar.m1.f(), cu2Var6.f(), M07, fg6.a0(null, null, 2131752174, Integer.valueOf(cu2Var6.f()))));
        arrayList.add(new es3(3, 4, fg6.M0(2131751768, null), fg6.a0(null, null, 2131751769, 4)));
        String M08 = fg6.M0(2131744988, null);
        cu2 cu2Var7 = yrVar.c2;
        arrayList.add(new es3(yrVar.b2.f(), cu2Var7.f(), M08, fg6.a0(null, null, 2131744989, Integer.valueOf(cu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            fs3 fs3Var = (fs3) ef9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            fs3Var.a((es3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = fs3Var.c;
            limitPreviewView.G = ((es3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        en4 en4Var;
        Context context = viewGroup.getContext();
        nvb nvbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? fs3Var = new fs3(context, nvbVar);
                yr3 yr3Var = this.r;
                LimitPreviewView limitPreviewView = fs3Var.c;
                limitPreviewView.setParentViewForGradien(yr3Var);
                limitPreviewView.setStaticGradinet(this.h);
                en4Var = fs3Var;
            } else {
                en4Var = new en4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = to9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(xr8.c(context.getDrawable(2131232495), xr8.d().a));
            j.addView(imageView, n0f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(fg6.M0(2131751307, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            qwb.X(textView, svb.G6, nvbVar);
            textView.setTypeface(ul.o());
            j.addView(textView, n0f.e(-2, -2, 16));
            b6Var.addView(j, n0f.e(-2, -2, 17));
            en4Var = b6Var;
        } else {
            en4Var = new en4(context, 64, (byte) 0);
        }
        return ez6.h(en4Var, en4Var, -1, -2);
    }
}
