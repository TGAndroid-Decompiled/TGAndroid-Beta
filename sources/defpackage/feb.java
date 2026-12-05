package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class feb extends a18 {
    public final Context c;
    public final ujb d;
    public final w73 e;
    public final kjb f;

    public feb(kjb kjbVar, Context context, ujb ujbVar, w73 w73Var) {
        this.f = kjbVar;
        this.c = context;
        this.d = ujbVar;
        this.e = w73Var;
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        vpcVar.removeView(frameLayout);
        wc8 wc8Var = (wc8) frameLayout.getChildAt(0);
        pl.D2(wc8Var);
        this.f.Q0.add(wc8Var);
    }

    @Override
    public final int b() {
        kjb kjbVar = this.f;
        ArrayList arrayList = kjbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return kjbVar.B0.size();
    }

    @Override
    public final Object e(vpc vpcVar, int i) {
        wc8 eebVar;
        long B0;
        Context context = this.c;
        kjb kjbVar = this.f;
        geb gebVar = new geb(kjbVar, context);
        ArrayList arrayList = kjbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        ujb ujbVar = this.d;
        if (!isEmpty) {
            eebVar = (wc8) arrayList.remove(0);
            eebVar.i1.a.getImageReceiver().v0(true, true);
            if (eebVar.Y1 != null) {
                eebVar.V1.y1();
                eebVar.V1.setAlpha(1.0f - eebVar.X3);
            }
            za9 za9Var = eebVar.Z1;
            if (za9Var != null) {
                za9Var.k();
            }
            za9 za9Var2 = eebVar.l3;
            if (za9Var2 != null) {
                za9Var2.k();
            }
            r rVar = eebVar.D2;
            if (rVar != null) {
                pl.D2(rVar);
                eebVar.D2.m();
                eebVar.D2 = null;
            }
            eebVar.setActive(false);
            eebVar.setIsVisible(false);
            eebVar.F2 = false;
            eebVar.I2.e(false, 0.0f);
            eebVar.f1 = null;
            eebVar.c3 = false;
            eebVar.h0();
        } else {
            eebVar = new eeb(this, this.c, ujbVar, kjbVar.I0, this.e);
        }
        gebVar.a = eebVar;
        eebVar.setAccount(kjbVar.z0);
        eebVar.setDelegate(kjbVar.C0);
        eebVar.setLongpressed(ujbVar.a1);
        gebVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = kjbVar.y0;
        if (arrayList2 != null) {
            if (ujbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            gebVar.c = arrayList3;
            fdb fdbVar = ujbVar.O0;
            if (!(fdbVar instanceof adb) && !(fdbVar instanceof hdb)) {
                gebVar.b = kjbVar.x0;
            } else {
                e97 f = fdbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = kjbVar.x0;
                } else {
                    B0 = e97.B0(f.k);
                }
                gebVar.b = B0;
            }
        } else {
            gebVar.c = null;
            gebVar.b = ((Long) kjbVar.B0.get(i)).longValue();
        }
        gebVar.addView(eebVar);
        eebVar.requestLayout();
        vpcVar.addView(gebVar);
        return gebVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
