package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class fs3 extends xe9 {
    public final ewb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final rs8 h;
    public int n;
    public as3 r;
    public final boolean s;

    public fs3(int i, ewb ewbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = ewbVar;
        rs8 rs8Var = new rs8(jwb.Ak, jwb.Bk, jwb.Ck, jwb.Dk, ewbVar);
        this.h = rs8Var;
        rs8Var.o = 0.0f;
        rs8Var.p = 0.0f;
        rs8Var.q = 1.0f;
        li7 s1 = li7.s1(i);
        String M0 = jh6.M0(2131749109, null);
        fs fsVar = s1.n4;
        arrayList.add(new gs3(fsVar.v3.f(), fsVar.w3.f(), M0, jh6.a0(null, null, 2131749110, Integer.valueOf(fsVar.w3.f()))));
        String M02 = jh6.M0(2131746906, null);
        gu2 gu2Var = fsVar.o1;
        arrayList.add(new gs3(fsVar.n1.f(), gu2Var.f(), M02, jh6.a0(null, null, 2131746907, Integer.valueOf(gu2Var.f()))));
        String M03 = jh6.M0(2131746247, null);
        gu2 gu2Var2 = fsVar.p1;
        arrayList.add(new gs3(fsVar.r3.f(), gu2Var2.f(), M03, jh6.a0(null, null, 2131746248, Integer.valueOf(gu2Var2.f()))));
        String M04 = jh6.M0(2131745558, null);
        gu2 gu2Var3 = fsVar.e1;
        arrayList.add(new gs3(fsVar.d1.f(), gu2Var3.f(), M04, jh6.a0(null, null, 2131745559, Integer.valueOf(gu2Var3.f()))));
        String M05 = jh6.M0(2131750798, null);
        gu2 gu2Var4 = fsVar.g1;
        arrayList.add(new gs3(fsVar.f1.f(), gu2Var4.f(), M05, jh6.a0(null, null, 2131750799, Integer.valueOf(gu2Var4.f()))));
        arrayList.add(new gs3(fsVar.u1.f(), fsVar.v1.f(), jh6.M0(2131753705, null), jh6.a0(null, null, 2131753706, Integer.valueOf(gu2Var4.f()))));
        arrayList.add(new gs3(fsVar.q1.f(), fsVar.r1.f(), jh6.M0(2131752529, null), jh6.a0(null, null, 2131752530, Integer.valueOf(gu2Var4.f()))));
        String M06 = jh6.M0(2131750565, null);
        gu2 gu2Var5 = fsVar.k1;
        arrayList.add(new gs3(fsVar.j1.f(), gu2Var5.f(), M06, jh6.a0(null, null, 2131750566, Integer.valueOf(gu2Var5.f()))));
        String M07 = jh6.M0(2131752174, null);
        gu2 gu2Var6 = fsVar.m1;
        arrayList.add(new gs3(fsVar.l1.f(), gu2Var6.f(), M07, jh6.a0(null, null, 2131752175, Integer.valueOf(gu2Var6.f()))));
        arrayList.add(new gs3(3, 4, jh6.M0(2131751769, null), jh6.a0(null, null, 2131751770, 4)));
        String M08 = jh6.M0(2131744965, null);
        gu2 gu2Var7 = fsVar.b2;
        arrayList.add(new gs3(fsVar.a2.f(), gu2Var7.f(), M08, jh6.a0(null, null, 2131744966, Integer.valueOf(gu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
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
    public final void t(zf9 zf9Var, int i) {
        if (zf9Var.f == 0) {
            hs3 hs3Var = (hs3) zf9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            hs3Var.a((gs3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = hs3Var.c;
            limitPreviewView.G = ((gs3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        hn4 hn4Var;
        Context context = viewGroup.getContext();
        ewb ewbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? hs3Var = new hs3(context, ewbVar);
                as3 as3Var = this.r;
                LimitPreviewView limitPreviewView = hs3Var.c;
                limitPreviewView.setParentViewForGradien(as3Var);
                limitPreviewView.setStaticGradinet(this.h);
                hn4Var = hs3Var;
            } else {
                hn4Var = new hn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = gp9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(ss8.c(context.getDrawable(2131232497), ss8.d().a));
            j.addView(imageView, b1f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(jh6.M0(2131751308, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            hxb.X(textView, jwb.G6, ewbVar);
            textView.setTypeface(am.o());
            j.addView(textView, b1f.e(-2, -2, 16));
            b6Var.addView(j, b1f.e(-2, -2, 17));
            hn4Var = b6Var;
        } else {
            hn4Var = new hn4(context, 64, (byte) 0);
        }
        return xz6.h(hn4Var, hn4Var, -1, -2);
    }
}
