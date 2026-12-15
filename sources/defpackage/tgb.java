package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class tgb extends g38 {
    public final Context c;
    public final nmb d;
    public final s83 e;
    public final dmb f;

    public tgb(dmb dmbVar, Context context, nmb nmbVar, s83 s83Var) {
        this.f = dmbVar;
        this.c = context;
        this.d = nmbVar;
        this.e = s83Var;
    }

    @Override
    public final void a(nsc nscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        nscVar.removeView(frameLayout);
        ef8 ef8Var = (ef8) frameLayout.getChildAt(0);
        bm.E2(ef8Var);
        this.f.Q0.add(ef8Var);
    }

    @Override
    public final int b() {
        dmb dmbVar = this.f;
        ArrayList arrayList = dmbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return dmbVar.B0.size();
    }

    @Override
    public final Object e(nsc nscVar, int i) {
        ef8 sgbVar;
        long B0;
        Context context = this.c;
        dmb dmbVar = this.f;
        ugb ugbVar = new ugb(dmbVar, context);
        ArrayList arrayList = dmbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        nmb nmbVar = this.d;
        if (!isEmpty) {
            sgbVar = (ef8) arrayList.remove(0);
            sgbVar.P0.a.getImageReceiver().v0(true, true);
            if (sgbVar.F1 != null) {
                sgbVar.C1.y1();
                sgbVar.C1.setAlpha(1.0f - sgbVar.E3);
            }
            jd9 jd9Var = sgbVar.G1;
            if (jd9Var != null) {
                jd9Var.k();
            }
            jd9 jd9Var2 = sgbVar.S2;
            if (jd9Var2 != null) {
                jd9Var2.k();
            }
            r rVar = sgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                sgbVar.k2.m();
                sgbVar.k2 = null;
            }
            sgbVar.setActive(false);
            sgbVar.setIsVisible(false);
            sgbVar.m2 = false;
            sgbVar.p2.e(false, 0.0f);
            sgbVar.M0 = null;
            sgbVar.J2 = false;
            sgbVar.Z();
        } else {
            sgbVar = new sgb(this, this.c, nmbVar, dmbVar.I0, this.e);
        }
        ugbVar.a = sgbVar;
        sgbVar.setAccount(dmbVar.z0);
        sgbVar.setDelegate(dmbVar.C0);
        sgbVar.setLongpressed(nmbVar.a1);
        ugbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = dmbVar.y0;
        if (arrayList2 != null) {
            if (nmbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ugbVar.c = arrayList3;
            ufb ufbVar = nmbVar.O0;
            if (!(ufbVar instanceof pfb) && !(ufbVar instanceof wfb)) {
                ugbVar.b = dmbVar.x0;
            } else {
                ab7 f = ufbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = dmbVar.x0;
                } else {
                    B0 = ab7.B0(f.k);
                }
                ugbVar.b = B0;
            }
        } else {
            ugbVar.c = null;
            ugbVar.b = ((Long) dmbVar.B0.get(i)).longValue();
        }
        ugbVar.addView(sgbVar);
        sgbVar.requestLayout();
        nscVar.addView(ugbVar);
        return ugbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
