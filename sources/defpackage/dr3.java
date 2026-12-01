package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class dr3 extends tb9 {
    public final atb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final rp8 h;
    public int n;
    public yq3 r;
    public final boolean s;

    public dr3(int i, atb atbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = atbVar;
        rp8 rp8Var = new rp8(etb.Ck, etb.Dk, etb.Ek, etb.Fk, atbVar);
        this.h = rp8Var;
        rp8Var.o = 0.0f;
        rp8Var.p = 0.0f;
        rp8Var.q = 1.0f;
        fg7 s1 = fg7.s1(i);
        String M0 = ue6.M0(2131749125, null);
        fr frVar = s1.l4;
        arrayList.add(new er3(frVar.u3.f(), frVar.v3.f(), M0, ue6.a0(null, null, 2131749126, Integer.valueOf(frVar.v3.f()))));
        String M02 = ue6.M0(2131746965, null);
        gt2 gt2Var = frVar.n1;
        arrayList.add(new er3(frVar.m1.f(), gt2Var.f(), M02, ue6.a0(null, null, 2131746966, Integer.valueOf(gt2Var.f()))));
        String M03 = ue6.M0(2131746306, null);
        gt2 gt2Var2 = frVar.o1;
        arrayList.add(new er3(frVar.q3.f(), gt2Var2.f(), M03, ue6.a0(null, null, 2131746307, Integer.valueOf(gt2Var2.f()))));
        String M04 = ue6.M0(2131745620, null);
        gt2 gt2Var3 = frVar.d1;
        arrayList.add(new er3(frVar.c1.f(), gt2Var3.f(), M04, ue6.a0(null, null, 2131745621, Integer.valueOf(gt2Var3.f()))));
        String M05 = ue6.M0(2131750796, null);
        gt2 gt2Var4 = frVar.f1;
        arrayList.add(new er3(frVar.e1.f(), gt2Var4.f(), M05, ue6.a0(null, null, 2131750797, Integer.valueOf(gt2Var4.f()))));
        arrayList.add(new er3(frVar.t1.f(), frVar.u1.f(), ue6.M0(2131753704, null), ue6.a0(null, null, 2131753705, Integer.valueOf(gt2Var4.f()))));
        arrayList.add(new er3(frVar.p1.f(), frVar.q1.f(), ue6.M0(2131752527, null), ue6.a0(null, null, 2131752528, Integer.valueOf(gt2Var4.f()))));
        String M06 = ue6.M0(2131750563, null);
        gt2 gt2Var5 = frVar.j1;
        arrayList.add(new er3(frVar.i1.f(), gt2Var5.f(), M06, ue6.a0(null, null, 2131750564, Integer.valueOf(gt2Var5.f()))));
        String M07 = ue6.M0(2131752172, null);
        gt2 gt2Var6 = frVar.l1;
        arrayList.add(new er3(frVar.k1.f(), gt2Var6.f(), M07, ue6.a0(null, null, 2131752173, Integer.valueOf(gt2Var6.f()))));
        arrayList.add(new er3(3, 4, ue6.M0(2131751767, null), ue6.a0(null, null, 2131751768, 4)));
        String M08 = ue6.M0(2131745033, null);
        gt2 gt2Var7 = frVar.a2;
        arrayList.add(new er3(frVar.Z1.f(), gt2Var7.f(), M08, ue6.a0(null, null, 2131745034, Integer.valueOf(gt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 0) {
            fr3 fr3Var = (fr3) zc9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            fr3Var.a((er3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = fr3Var.c;
            limitPreviewView.G = ((er3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        yl4 yl4Var;
        Context context = viewGroup.getContext();
        atb atbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? fr3Var = new fr3(context, atbVar);
                yq3 yq3Var = this.r;
                LimitPreviewView limitPreviewView = fr3Var.c;
                limitPreviewView.setParentViewForGradien(yq3Var);
                limitPreviewView.setStaticGradinet(this.h);
                yl4Var = fr3Var;
            } else {
                yl4Var = new yl4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = nm9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(sp8.c(context.getDrawable(2131232491), sp8.d().a));
            i2.addView(imageView, vxe.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(ue6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            cub.X(textView, etb.G6, atbVar);
            textView.setTypeface(gl.o());
            i2.addView(textView, vxe.e(-2, -2, 16));
            b6Var.addView(i2, vxe.e(-2, -2, 17));
            yl4Var = b6Var;
        } else {
            yl4Var = new yl4(context, 64, (byte) 0);
        }
        return rw6.h(yl4Var, yl4Var, -1, -2);
    }
}
