package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class efb extends b28 {
    public final Context c;
    public final ukb d;
    public final e83 e;
    public final kkb f;

    public efb(kkb kkbVar, Context context, ukb ukbVar, e83 e83Var) {
        this.f = kkbVar;
        this.c = context;
        this.d = ukbVar;
        this.e = e83Var;
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        mqcVar.removeView(frameLayout);
        zd8 zd8Var = (zd8) frameLayout.getChildAt(0);
        am.E2(zd8Var);
        this.f.Q0.add(zd8Var);
    }

    @Override
    public final int b() {
        kkb kkbVar = this.f;
        ArrayList arrayList = kkbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return kkbVar.B0.size();
    }

    @Override
    public final Object e(mqc mqcVar, int i) {
        zd8 dfbVar;
        long B0;
        Context context = this.c;
        kkb kkbVar = this.f;
        ffb ffbVar = new ffb(kkbVar, context);
        ArrayList arrayList = kkbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        ukb ukbVar = this.d;
        if (!isEmpty) {
            dfbVar = (zd8) arrayList.remove(0);
            dfbVar.O0.a.getImageReceiver().v0(true, true);
            if (dfbVar.E1 != null) {
                dfbVar.B1.y1();
                dfbVar.B1.setAlpha(1.0f - dfbVar.D3);
            }
            ec9 ec9Var = dfbVar.F1;
            if (ec9Var != null) {
                ec9Var.k();
            }
            ec9 ec9Var2 = dfbVar.R2;
            if (ec9Var2 != null) {
                ec9Var2.k();
            }
            r rVar = dfbVar.j2;
            if (rVar != null) {
                am.E2(rVar);
                dfbVar.j2.m();
                dfbVar.j2 = null;
            }
            dfbVar.setActive(false);
            dfbVar.setIsVisible(false);
            dfbVar.l2 = false;
            dfbVar.o2.e(false, 0.0f);
            dfbVar.L0 = null;
            dfbVar.I2 = false;
            dfbVar.Z();
        } else {
            dfbVar = new dfb(this, this.c, ukbVar, kkbVar.I0, this.e);
        }
        ffbVar.a = dfbVar;
        dfbVar.setAccount(kkbVar.z0);
        dfbVar.setDelegate(kkbVar.C0);
        dfbVar.setLongpressed(ukbVar.a1);
        ffbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = kkbVar.y0;
        if (arrayList2 != null) {
            if (ukbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ffbVar.c = arrayList3;
            feb febVar = ukbVar.O0;
            if (!(febVar instanceof aeb) && !(febVar instanceof heb)) {
                ffbVar.b = kkbVar.x0;
            } else {
                ca7 f = febVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = kkbVar.x0;
                } else {
                    B0 = ca7.B0(f.k);
                }
                ffbVar.b = B0;
            }
        } else {
            ffbVar.c = null;
            ffbVar.b = ((Long) kkbVar.B0.get(i)).longValue();
        }
        ffbVar.addView(dfbVar);
        dfbVar.requestLayout();
        mqcVar.addView(ffbVar);
        return ffbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
