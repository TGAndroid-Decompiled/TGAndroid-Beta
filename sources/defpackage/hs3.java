package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class hs3 extends gf9 {
    public final iwb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final bt8 h;
    public int n;
    public cs3 r;
    public final boolean s;

    public hs3(int i, iwb iwbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = iwbVar;
        bt8 bt8Var = new bt8(nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, iwbVar);
        this.h = bt8Var;
        bt8Var.o = 0.0f;
        bt8Var.p = 0.0f;
        bt8Var.q = 1.0f;
        xi7 s1 = xi7.s1(i);
        String M0 = kh6.M0(2131749117, null);
        fs fsVar = s1.n4;
        arrayList.add(new is3(fsVar.w3.f(), fsVar.x3.f(), M0, kh6.a0(null, null, 2131749118, Integer.valueOf(fsVar.x3.f()))));
        String M02 = kh6.M0(2131746914, null);
        hu2 hu2Var = fsVar.p1;
        arrayList.add(new is3(fsVar.o1.f(), hu2Var.f(), M02, kh6.a0(null, null, 2131746915, Integer.valueOf(hu2Var.f()))));
        String M03 = kh6.M0(2131746255, null);
        hu2 hu2Var2 = fsVar.q1;
        arrayList.add(new is3(fsVar.s3.f(), hu2Var2.f(), M03, kh6.a0(null, null, 2131746256, Integer.valueOf(hu2Var2.f()))));
        String M04 = kh6.M0(2131745566, null);
        hu2 hu2Var3 = fsVar.f1;
        arrayList.add(new is3(fsVar.e1.f(), hu2Var3.f(), M04, kh6.a0(null, null, 2131745567, Integer.valueOf(hu2Var3.f()))));
        String M05 = kh6.M0(2131750797, null);
        hu2 hu2Var4 = fsVar.h1;
        arrayList.add(new is3(fsVar.g1.f(), hu2Var4.f(), M05, kh6.a0(null, null, 2131750798, Integer.valueOf(hu2Var4.f()))));
        arrayList.add(new is3(fsVar.v1.f(), fsVar.w1.f(), kh6.M0(2131753704, null), kh6.a0(null, null, 2131753705, Integer.valueOf(hu2Var4.f()))));
        arrayList.add(new is3(fsVar.r1.f(), fsVar.s1.f(), kh6.M0(2131752528, null), kh6.a0(null, null, 2131752529, Integer.valueOf(hu2Var4.f()))));
        String M06 = kh6.M0(2131750564, null);
        hu2 hu2Var5 = fsVar.l1;
        arrayList.add(new is3(fsVar.k1.f(), hu2Var5.f(), M06, kh6.a0(null, null, 2131750565, Integer.valueOf(hu2Var5.f()))));
        String M07 = kh6.M0(2131752173, null);
        hu2 hu2Var6 = fsVar.n1;
        arrayList.add(new is3(fsVar.m1.f(), hu2Var6.f(), M07, kh6.a0(null, null, 2131752174, Integer.valueOf(hu2Var6.f()))));
        arrayList.add(new is3(3, 4, kh6.M0(2131751768, null), kh6.a0(null, null, 2131751769, 4)));
        String M08 = kh6.M0(2131744979, null);
        hu2 hu2Var7 = fsVar.c2;
        arrayList.add(new is3(fsVar.b2.f(), hu2Var7.f(), M08, kh6.a0(null, null, 2131744980, Integer.valueOf(hu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 0) {
            js3 js3Var = (js3) ig9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            js3Var.a((is3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = js3Var.c;
            limitPreviewView.G = ((is3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        in4 in4Var;
        Context context = viewGroup.getContext();
        iwb iwbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? js3Var = new js3(context, iwbVar);
                cs3 cs3Var = this.r;
                LimitPreviewView limitPreviewView = js3Var.c;
                limitPreviewView.setParentViewForGradien(cs3Var);
                limitPreviewView.setStaticGradinet(this.h);
                in4Var = js3Var;
            } else {
                in4Var = new in4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = op9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(ct8.c(context.getDrawable(2131232497), ct8.d().a));
            j.addView(imageView, k1f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(kh6.M0(2131751307, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            lxb.X(textView, nwb.G6, iwbVar);
            textView.setTypeface(bm.o());
            j.addView(textView, k1f.e(-2, -2, 16));
            b6Var.addView(j, k1f.e(-2, -2, 17));
            in4Var = b6Var;
        } else {
            in4Var = new in4(context, 64, (byte) 0);
        }
        return j07.h(in4Var, in4Var, -1, -2);
    }
}
