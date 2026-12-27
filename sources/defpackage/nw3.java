package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nw3 extends no9 {
    public final krd c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final z19 h;
    public int n;
    public iw3 r;
    public final boolean s;

    public nw3(int i, krd krdVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = krdVar;
        z19 z19Var = new z19(ord.uk, ord.vk, ord.wk, ord.xk, krdVar);
        this.h = z19Var;
        z19Var.o = 0.0f;
        z19Var.p = 0.0f;
        z19Var.q = 1.0f;
        kq7 w1 = kq7.w1(i);
        String M0 = qo6.M0(2131749021, null);
        ft ftVar = w1.r4;
        arrayList.add(new ow3(ftVar.C3.f(), ftVar.D3.f(), M0, qo6.a0(null, null, 2131749022, Integer.valueOf(ftVar.D3.f()))));
        String M02 = qo6.M0(2131746812, null);
        uw2 uw2Var = ftVar.v1;
        arrayList.add(new ow3(ftVar.u1.f(), uw2Var.f(), M02, qo6.a0(null, null, 2131746813, Integer.valueOf(uw2Var.f()))));
        String M03 = qo6.M0(2131746153, null);
        uw2 uw2Var2 = ftVar.w1;
        arrayList.add(new ow3(ftVar.y3.f(), uw2Var2.f(), M03, qo6.a0(null, null, 2131746154, Integer.valueOf(uw2Var2.f()))));
        String M04 = qo6.M0(2131745464, null);
        uw2 uw2Var3 = ftVar.l1;
        arrayList.add(new ow3(ftVar.k1.f(), uw2Var3.f(), M04, qo6.a0(null, null, 2131745465, Integer.valueOf(uw2Var3.f()))));
        String M05 = qo6.M0(2131750762, null);
        uw2 uw2Var4 = ftVar.n1;
        arrayList.add(new ow3(ftVar.m1.f(), uw2Var4.f(), M05, qo6.a0(null, null, 2131750763, Integer.valueOf(uw2Var4.f()))));
        arrayList.add(new ow3(ftVar.B1.f(), ftVar.C1.f(), qo6.M0(2131753673, null), qo6.a0(null, null, 2131753674, Integer.valueOf(uw2Var4.f()))));
        arrayList.add(new ow3(ftVar.x1.f(), ftVar.y1.f(), qo6.M0(2131752497, null), qo6.a0(null, null, 2131752498, Integer.valueOf(uw2Var4.f()))));
        String M06 = qo6.M0(2131750529, null);
        uw2 uw2Var5 = ftVar.r1;
        arrayList.add(new ow3(ftVar.q1.f(), uw2Var5.f(), M06, qo6.a0(null, null, 2131750530, Integer.valueOf(uw2Var5.f()))));
        String M07 = qo6.M0(2131752139, null);
        uw2 uw2Var6 = ftVar.t1;
        arrayList.add(new ow3(ftVar.s1.f(), uw2Var6.f(), M07, qo6.a0(null, null, 2131752140, Integer.valueOf(uw2Var6.f()))));
        arrayList.add(new ow3(3, 4, qo6.M0(2131751733, null), qo6.a0(null, null, 2131751734, 4)));
        String M08 = qo6.M0(2131744842, null);
        uw2 uw2Var7 = ftVar.i2;
        arrayList.add(new ow3(ftVar.h2.f(), uw2Var7.f(), M08, qo6.a0(null, null, 2131744843, Integer.valueOf(uw2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            pw3 pw3Var = (pw3) pp9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            pw3Var.a((ow3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = pw3Var.c;
            limitPreviewView.J = ((ow3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        os4 os4Var;
        Context context = viewGroup.getContext();
        krd krdVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? pw3Var = new pw3(context, krdVar);
                iw3 iw3Var = this.r;
                LimitPreviewView limitPreviewView = pw3Var.c;
                limitPreviewView.setParentViewForGradien(iw3Var);
                limitPreviewView.setStaticGradinet(this.h);
                os4Var = pw3Var;
            } else {
                os4Var = new os4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 13);
            LinearLayout j = de9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(a29.c(context.getDrawable(2131232502), a29.d().a));
            j.addView(imageView, tzg.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(qo6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            qsd.X(textView, ord.A6, krdVar);
            textView.setTypeface(an.o());
            j.addView(textView, tzg.e(-2, -2, 16));
            b6Var.addView(j, tzg.e(-2, -2, 17));
            os4Var = b6Var;
        } else {
            os4Var = new os4(context, 64, (byte) 0);
        }
        return qz6.h(os4Var, os4Var, -1, -2);
    }
}
